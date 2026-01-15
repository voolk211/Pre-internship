package org.example.Skynet;

import java.util.*;
import java.util.concurrent.*;

public class RobotFactorySimulation {
    public static void main(String[] args) {
        BlockingQueue<Part> storage = new LinkedBlockingQueue<>();
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        Factory factory = new Factory(storage);
        Faction world = new Faction("World", storage, Strategy.FIRST_N_PARTS);
        Faction wednesday = new Faction("Wednesday", storage, Strategy.N_LEAST_COMMON_DETAILS_IN_ORDER);
        try{
            for (int day = 1; day < 101; day++) {
                System.out.println("======= DAY "+day+" ==========");
                Future<?> factoryFuture = executorService.submit(factory);
                try {
                    factoryFuture.get(5, TimeUnit.SECONDS);
                } catch (ExecutionException | InterruptedException | TimeoutException e) {
                    throw new RuntimeException(e);
                }
                List<Faction> factions= Arrays.asList(world, wednesday);
                List<Future<?>> factionFutures = new ArrayList<>();
                Collections.shuffle(factions);
                for (Faction f: factions){
                    factionFutures.add(executorService.submit(f));
                }
                try {
                    for(Future<?> factionFuture: factionFutures){
                        factionFuture.get(5,TimeUnit.SECONDS);
                    }
                } catch (ExecutionException | InterruptedException | TimeoutException e) {
                    throw new RuntimeException(e);
                }
            }
        } finally{
            executorService.shutdown();
            try{
                if(!executorService.awaitTermination(1, TimeUnit.SECONDS)){
                    executorService.shutdownNow();
                }
            } catch (InterruptedException e) {
                executorService.shutdownNow();
                throw new RuntimeException(e);
            }
        }
        System.out.println("SIMULATION COMPLETE");
        System.out.println("Final inventory: " + storage.size() + " parts");
        System.out.println("World robots: " + world.getRobotCount());
        System.out.println(world.getInventory());
        System.out.println("Wednesday robots: " + wednesday.getRobotCount());
        System.out.println(wednesday.getInventory());
    }
}

