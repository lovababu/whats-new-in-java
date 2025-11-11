package org.avol.jdk21.virtualthreads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ExecutorServiceVTMain {

    public static void main(String[] args) {
        try (ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor()) {
            long currtime = System.currentTimeMillis();
            for (int i = 0; i < 4; i++) {
                executorService.submit(new Webcrawler("https://www.google.com/", null));
            }
            executorService.shutdown();
            if(executorService.awaitTermination(Integer.MAX_VALUE, TimeUnit.SECONDS)) {
                System.out.println("All tasks completed successfully.");
            }
            System.out.println("Total time(ms): " + (System.currentTimeMillis() - currtime));
            System.out.println("Done..");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
