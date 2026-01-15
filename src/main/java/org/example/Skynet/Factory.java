package org.example.Skynet;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadLocalRandom;

public class Factory implements Runnable{
    private BlockingQueue<Part> storage;

    public Factory(BlockingQueue<Part> storage){
        this.storage = storage;
    }

    public BlockingQueue<Part> getStorage() {
        return storage;
    }

    public void setStorage(BlockingQueue<Part> storage) {
        this.storage = storage;
    }

    public void run(){
        int numberOfParts = ThreadLocalRandom.current().nextInt(1,11);
          for (int i = 0; i < numberOfParts; i++) {
            Part part = Part.values()[ThreadLocalRandom.current().nextInt(Part.values().length)];
            storage.offer(part);
        }
    }
}
