package org.example.Skynet;

import java.util.*;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadLocalRandom;

public class Faction implements Runnable {
    private String name;
    private BlockingQueue<Part> storage;
    private Map<Part, Integer> inventory = new HashMap<>();
    private Strategy strategy;

    public Faction(String name, BlockingQueue<Part> storage, Strategy strategy) {
        this.name = name;
        this.storage = storage;
        this.strategy = strategy;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BlockingQueue<Part> getStorage() {
        return storage;
    }

    public void setStorage(BlockingQueue<Part> storage) {
        this.storage = storage;
    }

    public Strategy getStrategy() {
        return strategy;
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    public Map<Part, Integer> getInventory(){
        return this.inventory;
    }

    public void setInventory(Map<Part, Integer> inventory) {
        this.inventory = inventory;
    }

    private static List<Part> leastCommonParts(Map<Part, Integer> inventory){
        return new ArrayList<>(inventory.isEmpty()
                ? Arrays.asList(Part.values())
                : inventory.entrySet().stream()
                .sorted(Map.Entry.<Part, Integer>comparingByValue()
                        .thenComparing(Map.Entry.comparingByKey()))
                .map(Map.Entry::getKey)
                .toList());
    }

    public void run() {
        int numberOfParts = ThreadLocalRandom.current().nextInt(1, 6);
            if (this.strategy == Strategy.FIRST_N_PARTS) {
            for (int i = 0; i < numberOfParts; i++) {
                Part p = storage.poll();
                if (p == null) break;
                inventory.merge(p, 1, Integer::sum);
                }
            }
        else if (this.strategy == Strategy.N_LEAST_COMMON_DETAILS_IN_ORDER) {

            while (numberOfParts != 0) {
                List<Part> leastCommonParts = leastCommonParts(inventory);
                if (leastCommonParts.size()<Part.values().length) {
                    for (Part part : Part.values()) {
                        if (!leastCommonParts.contains(part)) leastCommonParts.add(part);
                    }
                }
                int storageSize = storage.size();
                if (storageSize==0) break;
                for (Part leastCommonPart : leastCommonParts) {
                    boolean findPart = false;
                    storageSize = storage.size();
                    if (storageSize==0) break;
                    for (int i = 0; i < storageSize; i++) {
                        Part p = storage.poll();
                        if (p==null) break;
                        if (p == leastCommonPart) {
                            findPart = true;
                            numberOfParts--;
                            inventory.merge(leastCommonPart, 1, Integer::sum);
                            break;
                        }
                        storage.offer(p);
                    }
                    if (findPart) break;
                }
            }
        }
    }

    public int getRobotCount() {
         return inventory.entrySet().stream().map(entry->{
             if (entry.getKey()==Part.HAND || entry.getKey()==Part.FEET) return new AbstractMap.SimpleEntry<Part, Integer>(entry.getKey(), entry.getValue()/2);
             return entry;}).min(Map.Entry.comparingByValue()).orElse(new AbstractMap.SimpleEntry<Part, Integer>(Part.HEAD, 0)).getValue();

    }
}
