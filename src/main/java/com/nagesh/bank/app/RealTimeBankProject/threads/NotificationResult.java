package com.nagesh.bank.app.RealTimeBankProject.threads;

import java.util.List;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

enum NotificationChannel { EMAIL, SMS, PUSH }
final  class NotificationResult {

    final NotificationChannel channel;
    final boolean success;
    final String message;

    NotificationResult(NotificationChannel channel, boolean success, String message) {
        this.channel = channel;
        this.success = success;
        this.message = message;
    }
    static NotificationResult success(NotificationChannel channel, String msg) {
        return new NotificationResult(channel, true, msg);
    }


    static NotificationResult failed(NotificationChannel channel, String error) {
        return new NotificationResult(channel, false, error);
    }


    public String toString() {
        return channel + "{" + (success ? "OK" : "FAILED") + ", " + message + "}";
    }
}
interface NotificationSender {
    CompletableFuture<NotificationResult> sendEmailAsync(String customerId, String body);
    CompletableFuture<NotificationResult> sendSmsAsync(String customerId, String body);
    CompletableFuture<NotificationResult> sendPushAsync(String customerId, String body);
}
/**
 * Fake sender: simulates delays and occasional failures. In production replace with async HTTP/SMTP clients
 * that return CompletableFutures.
 */
class FakeNotificationSender implements NotificationSender {
    private final ExecutorService executor;
    private final Random rnd = new Random();


    FakeNotificationSender(ExecutorService executor) {
        this.executor = executor;
    }


    private CompletableFuture<NotificationResult> simulate(NotificationChannel channel, String customerId, String body) {
        return CompletableFuture.supplyAsync(() -> {
            int delay = 300 + rnd.nextInt(900); // 300..1200ms
            try { Thread.sleep(delay); } catch (InterruptedException ex) { Thread.currentThread().interrupt(); throw new RuntimeException(ex); }
// 20% chance to fail
            if (rnd.nextInt(10) < 2) throw new RuntimeException("simulated send failure");
            return NotificationResult.success(channel, "delivered in " + delay + " ms");
        }, executor);
    }
    @Override
    public CompletableFuture<NotificationResult> sendEmailAsync(String customerId, String body) {
        return simulate(NotificationChannel.EMAIL, customerId, body);
    }


    @Override
    public CompletableFuture<NotificationResult> sendSmsAsync(String customerId, String body) {
        return simulate(NotificationChannel.SMS, customerId, body);
    }


    @Override
    public CompletableFuture<NotificationResult> sendPushAsync(String customerId, String body) {
        return simulate(NotificationChannel.PUSH, customerId, body);
    }
}
final class NotificationSummary {
    final int successCount;
    final int total;
    final List<String> failures;


    NotificationSummary(int successCount, int total, List<String> failures) {
        this.successCount = successCount;
        this.total = total;
        this.failures = failures;
    }


    public String toString() {
        return "NotificationSummary{success=" + successCount + ", total=" + total + ", failures=" + failures + "}";
    }
}


/**
 * Manager that fans out to channels, applies per-channel timeouts, and aggregates results.
 */
class NotificationManager {
    private final NotificationSender sender;
    private final ScheduledExecutorService scheduler;


    NotificationManager(NotificationSender sender, ScheduledExecutorService scheduler) {
        this.sender = sender;
        this.scheduler = scheduler;
    }


    // Convert a CompletableFuture that *may* complete normally or exceptionally into a CompletableFuture
// that always completes normally with a NotificationResult. If the original takes longer than timeoutMs,
// the returned future will complete with a failed NotificationResult.
    private CompletableFuture<NotificationResult> withTimeoutAndFallback(
            CompletableFuture<NotificationResult> cf,
            long timeoutMs,
            NotificationChannel channel) {


        final CompletableFuture<NotificationResult> result = new CompletableFuture<>();


// schedule a timeout that will complete result with a failure if original is too slow
        scheduler.schedule(() -> {
            result.complete(NotificationResult.failed(channel, "timeout after " + timeoutMs + " ms"));
        }, timeoutMs, TimeUnit.MILLISECONDS);


// when original completes, settle the result (no-op if timeout already completed it)
        cf.whenComplete((r, ex) -> {
            if (ex != null) result.complete(NotificationResult.failed(channel, ex.getMessage()));
            else result.complete(r);
        });


        return result;
    }


}