package org.avol.jdk21.virtualthreads;

import java.util.concurrent.CountDownLatch;

public class VirtualThreadMain {
    public static void main(String[] args) throws InterruptedException {
        Thread.Builder.OfVirtual vt = Thread.ofVirtual().name("vt-", 1);
        CountDownLatch latch = new CountDownLatch(4);
        long currtime = System.currentTimeMillis();
        vt.start(new Webcrawler("https://www.google.com/", latch));
        vt.start(new Webcrawler("https://www.google.com/", latch));
        vt.start(new Webcrawler("https://www.google.com/", latch));
        vt.start(new Webcrawler("https://www.google.com/", latch));

        latch.await();
        System.out.println("Total timme(ms): " + (System.currentTimeMillis() - currtime));
        System.out.println("Done..");
    }
}
