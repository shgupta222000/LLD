package DesignDataStructures.RateLimiter;
/*
Clarify
The Token Bucket algorithm:

The bucket holds up to N tokens.

Tokens refill at a fixed rate.

Each request consumes one token.

If there’s a token → allow request.

If bucket is empty → reject.

Key:

Allows bursts up to bucket size.

Smooths traffic → perfect for APIs.

✅ Core Idea
Maintain:

capacity: max tokens.

tokens: current tokens.

refillRate: tokens per second.

lastRefillTimestamp: when we last refilled.

On request:

Refill based on time passed.

If tokens available → consume one.

Else → reject.
 */
public class TokenBucket {
    private final int capacity;
    private final int refillRate;
    private double tokens;
    private long lastRefillTimestamp;


    public TokenBucket(int capacity, int refillRate) {
        this.capacity = capacity;
        this.refillRate = refillRate;
        this.tokens = capacity;
        this.lastRefillTimestamp = System.nanoTime();
    }
    public synchronized boolean allowRequest() {
        refill();

        if (tokens >= 1) {
            tokens -= 1;
            return true; // Allow
        } else {
            return false; // Rate limited
        }
    }

    private void refill() {
        long now = System.nanoTime();
        double secondsPassed = (now - lastRefillTimestamp) / 1_000_000_000.0;
        double tokensToAdd = secondsPassed * refillRate;

        tokens = Math.min(capacity, tokens + tokensToAdd);
        lastRefillTimestamp = now;
    }
    public static void main(String[] args) throws InterruptedException {
        TokenBucket limiter = new TokenBucket(5, 2);
        for (int i = 0; i < 10; i++) {
            System.out.println("Allowed? " + limiter.allowRequest());
            Thread.sleep(200); // to see refill
        }
    }

}
/*
How to Explain
🗣️ “The Token Bucket keeps track of how many tokens are available.
Each request takes a token.
I calculate how much time passed since the last request and add new tokens proportionally.
The bucket never exceeds its capacity.
This smooths out bursts — short bursts are fine, but sustained over-limit requests are blocked.”

⏱️ Time: O(1)
📦 Space: O(1)

✅ Why it’s popular:

Widely used for API rate limits, network shaping.

Easy to tune: capacity controls burst size, refill rate controls steady rate.
 */