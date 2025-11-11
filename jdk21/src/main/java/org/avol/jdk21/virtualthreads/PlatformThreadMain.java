package org.avol.jdk21.virtualthreads;

import java.util.concurrent.CountDownLatch;

public class PlatformThreadMain {

    public static void main(String[] args) throws InterruptedException {
        Thread.Builder.OfPlatform pt = Thread.ofPlatform().name("Pt", 1);
        CountDownLatch latch = new CountDownLatch(4);
        long currtime = System.currentTimeMillis();
        pt.start(new Webcrawler("https://www.google.com/", latch));
        pt.start(new Webcrawler("https://www.google.com/", latch));
        pt.start(new Webcrawler("https://www.google.com/", latch));
        pt.start(new Webcrawler("https://www.google.com/", latch));

        latch.await();
        System.out.println("Total timme(ms): " + (System.currentTimeMillis() - currtime)); //Total timme(ms): 1246
        System.out.println("Done..");
    }
}
