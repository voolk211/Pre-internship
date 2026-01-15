package org.example.MiniSpring;

import java.io.File;
import java.lang.reflect.*;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Paths;
import java.util.*;


public class MiniApplicationContext {
    private final Map<Class<?>, Object> storage = new HashMap<>();
    private final Set<Class<?>> managedClasses = new HashSet<>();
    private final Map<Class<?>, String> beanScopes = new HashMap<>();
   public MiniApplicationContext(String packageName) {
       scanAndRegisterBeans(scanning(packageName));
   }

   public List<File> scanning(String folderPath){
       String path = folderPath.replace('.', '/');
       ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
       URL resource = classLoader.getResource(path);
       assert resource != null;
       File file;
       try {
           file = Paths.get(resource.toURI()).toFile();
       } catch (URISyntaxException e) {
           throw new RuntimeException(e);
       }


       return new ArrayList<>(scanDirectory(file));
   }

   private List<File> scanDirectory(File files){
       List<File> list = new ArrayList<>();
       if (files.isFile()) list.add(files);
       else for(File file: Objects.requireNonNull(files.listFiles())) list.addAll(scanDirectory(file));
       return list;
   }

   public void scanAndRegisterBeans(List<File> files) {
       ClassLoader loader = Thread.currentThread().getContextClassLoader();
       URL root = loader.getResource("");
       assert root != null;
       File baseDir;
       try {
           baseDir = Paths.get(root.toURI()).toFile();
       } catch (URISyntaxException e) {
           throw new RuntimeException(e);
       }

       for(File file : files) {
           if (!file.getAbsolutePath().endsWith(".class")) continue;
           String className = file.getAbsolutePath()
                   .substring(baseDir.getAbsolutePath().length() + 1)
                   .replace('/', '.')
                   .replace('\\', '.')
                   .replace(".class", "");
           if (className.startsWith("module-info") || className.startsWith("package-info")) continue;
           try {
               Class<?> clazz;
               try {
                   clazz = Class.forName(className);
               } catch (ClassNotFoundException | NoClassDefFoundError e) {
                   System.err.println("Skipping class '" + className + "': " + e);
                   continue;
               }
               if (clazz.isInterface() ||
                   Modifier.isAbstract(clazz.getModifiers()) ||
                   clazz.isAnnotation())
                   continue;
               if (clazz.isAnnotationPresent(Component.class)) {
                   String scope = "singleton";
                   if (clazz.isAnnotationPresent(Scope.class)) scope = clazz.getAnnotation(Scope.class).value().toLowerCase();
                   if (scope.equals("singleton")){
                       Constructor<?> constructor = clazz.getDeclaredConstructor();
                       constructor.setAccessible(true);
                       Object instance = constructor.newInstance();
                       storage.put(clazz, instance);
                   }
                   beanScopes.put(clazz, scope);
                   managedClasses.add(clazz);
               }
           } catch (Exception e) {
               System.err.println("Instantiation failed for '" + className + "': " + e);
           }
       }

       for (Map.Entry<Class<?>, Object> entry : storage.entrySet()) {
           Class<?> clazz = entry.getKey();
           Object instance = entry.getValue();
           injectDependencies(instance, clazz);
       }

       for (Map.Entry<Class<?>, Object> entry : storage.entrySet()) {
           Class<?> clazz = entry.getKey();
           Object instance = entry.getValue();
           afterPropertiesSet(instance, clazz);
       }
   }

    public Set<Class<?>> getManagedClasses() {
        return new HashSet<>(managedClasses);
    }

   private void afterPropertiesSet(Object instance, Class<?> clazz){
       if (instance instanceof InitializingBean){
           ((InitializingBean) instance).afterPropertiesSet();
       }
   }

    private void injectDependencies(Object instance, Class<?> clazz) {
        for(Field field: clazz.getDeclaredFields()){
            if(field.isAnnotationPresent(Autowired.class)){
                Class<?> fieldType = field.getType();
                if (!managedClasses.contains(fieldType)) {
                    throw new IllegalStateException("No bean of type '" + fieldType.getSimpleName());
                }
                Object dependency;
                String scope = beanScopes.getOrDefault(fieldType, "singleton");
                if (scope.equals("singleton")){
                    dependency = storage.get(fieldType);
                }
                else if (scope.equals("prototype")){
                    dependency = createPrototypeBean(fieldType);
                }
                else {
                    throw new IllegalStateException(
                            "No bean of type '" + fieldType.getSimpleName() +
                                    "' found for field '" + field.getName() +
                                    "' in '" + clazz.getSimpleName() + "'");
                }
                field.setAccessible(true);
                try {
                    field.set(instance,dependency);
                }
                catch (IllegalAccessException e) {
                    throw new RuntimeException("Failed to inject field: " + field, e);
                }
            }
        }
    }

    private <T> T createPrototypeBean(Class<T> clazz){
        try {
            Constructor<T> constructor = clazz.getDeclaredConstructor();
            constructor.setAccessible(true);
            T instance = constructor.newInstance();
            injectDependencies(instance, clazz);
            afterPropertiesSet(instance, clazz);
            return instance;
        } catch (NoSuchMethodException | InvocationTargetException | InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public <T> T getBean(Class<T> type){
        if (!managedClasses.contains(type)) {
            throw new IllegalStateException("No bean of type "+ type.getName() +" is defined");
        }
        String scope = beanScopes.getOrDefault(type, "singleton");
        if (scope.equals("singleton")){
            return (T) storage.get(type);
        }
        else if (scope.equals("prototype")){
            return createPrototypeBean(type);
        }
        else {
            throw new IllegalStateException("Unsupported scope: " + scope);
        }
    }

    public static void main(String[] args) {
        MiniApplicationContext miniApplicationContext = new MiniApplicationContext("org.example");
    }

    public Map<Class<?>, String> getBeanScopes() {
       return beanScopes;
    }
}
