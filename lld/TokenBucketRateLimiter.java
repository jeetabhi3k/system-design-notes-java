/**
 * Thread-safe in-memory Token Bucket Rate Limiter.
 * Note: For multi-instance deployments, move state to a shared store (e.g., Redis + Lua).
 */
public class TokenBucketRateLimiter {

    private final long capacity;
    private final double refillTokensPerMs;
    private double availableTokens;
    private long lastRefillTimestampMs;

    public TokenBucketRateLimiter(long capacity, double refillTokensPerSecond) {
        if (capacity <= 0 || refillTokensPerSecond <= 0) {
            throw new IllegalArgumentException("Capacity and refill rate must be positive");
        }
        this.capacity = capacity;
        this.refillTokensPerMs = refillTokensPerSecond / 1000.0;
        this.availableTokens = capacity;
        this.lastRefillTimestampMs = System.currentTimeMillis();
    }

    public synchronized boolean tryAcquire() {
        refill();
        if (availableTokens >= 1.0) {
            availableTokens -= 1.0;
            return true;
        }
        return false;
    }

    private void refill() {
        long now = System.currentTimeMillis();
        long elapsed = Math.max(0L, now - lastRefillTimestampMs);
        if (elapsed > 0) {
            availableTokens = Math.min(capacity, availableTokens + elapsed * refillTokensPerMs);
            lastRefillTimestampMs = now;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        TokenBucketRateLimiter limiter = new TokenBucketRateLimiter(3, 2.0);
        for (int i = 1; i <= 5; i++) {
            System.out.println("req " + i + " allowed=" + limiter.tryAcquire());
        }
        Thread.sleep(600);
        System.out.println("after refill allowed=" + limiter.tryAcquire());
    }
}
