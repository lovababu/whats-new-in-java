package org.avol.jdk21.virtualthreads;

import java.net.InetSocketAddress;
import java.net.ProxySelector;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CountDownLatch;

public class Webcrawler implements Runnable {

    private final String url;
    private final CountDownLatch latch;
    Webcrawler(String url, CountDownLatch latch) {
        this.url = url;
        this.latch = latch;
    }

    private String crawl(String url) {
        try (HttpClient httpClient = HttpClient.newBuilder()
                .proxy(ProxySelector.of(InetSocketAddress.createUnresolved("proxy.cat.com", 80)))
                .build()) {   //httpclient is auto closable now.
            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();
            HttpResponse<String> res = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            return res.body();
        } catch (Exception e) {
            e.printStackTrace();
            return e.getMessage();
        }
    }

    /**
     * Runs this operation.
     */
    @Override
    public void run() {
        System.out.println(crawl(this.url));
        System.out.println(Thread.currentThread().getName() + " >>>>>>>>>>>>>>>>>>>>> " + " Completed.");
        this.latch.countDown();
    }
}
