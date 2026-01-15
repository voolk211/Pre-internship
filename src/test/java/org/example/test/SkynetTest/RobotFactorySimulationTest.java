package org.example.test.SkynetTest;

import org.example.Skynet.Faction;
import org.example.Skynet.Factory;
import org.example.Skynet.Part;
import org.example.Skynet.Strategy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;



public class RobotFactorySimulationTest {


    @Test
    void getRobotCount_shouldReturnNumberOfRobots(){
        Faction faction = new Faction("Faction", new LinkedBlockingQueue<>(), Strategy.FIRST_N_PARTS);
        Faction faction0 = new Faction("Faction", new LinkedBlockingQueue<>(), Strategy.N_LEAST_COMMON_DETAILS_IN_ORDER);
        Map<Part, Integer> inventory = new HashMap<>(Map.of(Part.HEAD,  5,
                                                            Part.FEET,9,
                                                            Part.HAND, 7,
                                                            Part.TORSO, 15));
        faction.setInventory(inventory);
        assertEquals(3, faction.getRobotCount());
        assertEquals(0, faction0.getRobotCount());
    }

    @Test
    void run_shouldFillStorageFactory(){
        Factory factory = new Factory(new LinkedBlockingQueue<>());
        Factory factory0 = new Factory(new LinkedBlockingQueue<>());
        factory.run();
        assertTrue(!factory.getStorage().isEmpty() && factory.getStorage().size()<=10);
        assertTrue(factory0.getStorage().isEmpty());
    }

    @Test
    void run_shouldFillStorageFaction_FIRST_N_PARTS(){
        Faction faction1 = new Faction("Faction1", new LinkedBlockingQueue<>(Arrays.asList(Part.HEAD,Part.FEET,Part.HAND,Part.FEET,Part.TORSO,Part.HAND)), Strategy.FIRST_N_PARTS);
        Faction faction2 = new Faction("Faction2", new LinkedBlockingQueue<>(Arrays.asList(Part.HEAD,Part.FEET,Part.HAND)), Strategy.FIRST_N_PARTS);
        Faction faction0 = new Faction("Faction0", new LinkedBlockingQueue<>(), Strategy.FIRST_N_PARTS);

        Part lastElement = Part.HAND;

        faction0.run();
        faction1.run();
        faction2.run();
        
        List<Part> remaining1 = new ArrayList<>(faction1.getStorage());

        assertTrue(!faction1.getInventory().isEmpty() && faction1.getInventory().values().stream().mapToDouble(v -> v).sum()<=5);
        assertEquals(lastElement, remaining1.get(remaining1.size()-1));
        assertTrue(faction0.getStorage().isEmpty());
        assertTrue(!faction2.getInventory().isEmpty() && faction2.getInventory().values().stream().mapToDouble(v -> v).sum()<=5);
    }

    @Test
    void run_shouldFillStorageFaction_N_LEAST_COMMON_DETAILS_IN_ORDER() {
        Faction faction1 = new Faction("Faction1", new LinkedBlockingQueue<>(Arrays.asList(Part.HEAD, Part.FEET, Part.HAND, Part.FEET, Part.TORSO, Part.HAND)), Strategy.N_LEAST_COMMON_DETAILS_IN_ORDER);
        faction1.setInventory(new HashMap<>(Map.of(Part.HEAD, 5,
                Part.FEET, 9,
                Part.HAND, 7,
                Part.TORSO, 15)));
        faction1.run();

        Faction faction2 = new Faction("Faction2", new LinkedBlockingQueue<>(Arrays.asList(Part.HEAD, Part.FEET, Part.HAND, Part.FEET, Part.TORSO, Part.HAND)), Strategy.N_LEAST_COMMON_DETAILS_IN_ORDER);
        faction2.setInventory(new HashMap<>(Map.of(Part.HEAD, 1,
                Part.FEET, 1,
                Part.HAND, 2,
                Part.TORSO, 2)));
        faction2.run();

        assertEquals(15, faction1.getInventory().get(Part.TORSO));
        assertEquals(2, faction2.getInventory().get(Part.HEAD));
    }

    @Test
    void FactionsCantMakeDuplicatesFromStorage(){
        BlockingQueue<Part> sharedStorage = new LinkedBlockingQueue<>();
        sharedStorage.offer(Part.HEAD);

        Faction world = new Faction("World", sharedStorage, Strategy.FIRST_N_PARTS);
        Faction wednesday = new Faction("Wednesday", sharedStorage, Strategy.FIRST_N_PARTS);

        CountDownLatch startLatch = new CountDownLatch(1);
        CountDownLatch endLatch = new CountDownLatch(2);

        Runnable worldTask = () -> {
            try {
                startLatch.await();
                world.run();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                endLatch.countDown();
            }
        };

        Runnable wednesdayTask = () -> {
            try {
                startLatch.await();
                wednesday.run();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                endLatch.countDown();
            }
        };

        ExecutorService exec = Executors.newFixedThreadPool(2);
        exec.submit(worldTask);
        exec.submit(wednesdayTask);

        startLatch.countDown();
        try {
            assertTrue(endLatch.await(1, TimeUnit.SECONDS));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        exec.shutdownNow();

        int worldParts = world.getInventory().values().stream().mapToInt(Integer::intValue).sum();
        int wedParts  = wednesday.getInventory().values().stream().mapToInt(Integer::intValue).sum();

        assertTrue((worldParts == 1) ^ (wedParts == 1));
        assertEquals(0, sharedStorage.size());

    }

}
