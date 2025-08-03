package DesignDataStructures.RateLimiter;
/*
 Clarify
The Leaky Bucket algorithm:

Conceptually, it’s a bucket with a hole that leaks requests at a steady rate.

Incoming requests add “drops” to the bucket.

The bucket leaks drops at a fixed rate.

If the bucket overflows → requests are rejected.

Ensures steady outflow → smooth traffic, no sudden spikes.

Key difference vs. Token Bucket:

Token Bucket: allows short bursts up to capacity.

Leaky Bucket: strictly enforces output rate.

✅ Core Idea
Keep:

capacity: bucket max size.

leakRate: drops per second.

water: current level.

lastLeakTimestamp: last time the bucket leaked.

On each request:

Leak water proportionally to time passed.

If enough capacity → accept and add water.

Else → reject.


 */
public class LeakyBucketRateLimiter {
    private final int capacity;
    private final double leakRate; // drops per second
    private double water;
    private long lastLeakTimestamp;

    public LeakyBucketRateLimiter(int capacity, double leakRate) {
        this.capacity = capacity;
        this.leakRate = leakRate;
        this.water = 0;
        this.lastLeakTimestamp = System.nanoTime();
    }

    public synchronized boolean allowRequest() {
        leak();

        if (water < capacity) {
            water += 1;
            return true; // Allow request
        } else {
            return false; // Bucket overflow → rate limited
        }
    }

    private void leak() {
        long now = System.nanoTime();
        double secondsPassed = (now - lastLeakTimestamp) / 1_000_000_000.0;
        double leaked = secondsPassed * leakRate;

        water = Math.max(0, water - leaked);
        lastLeakTimestamp = now;
    }
}
/*
“In the Leaky Bucket, the bucket holds water (requests).
Water leaks out at a steady rate — so requests are processed at a fixed speed.
New requests add water.
If the bucket overflows, requests are rejected.
This strictly smooths spikes — unlike the Token Bucket, it does not allow sudden bursts.”

⏱️ Time: O(1)
📦 Space: O(1)

✅ When to use:

Good for traffic shaping on network routers.

Smooths big bursts into steady streams.

| Type                 | Allows Bursts | Smooths Traffic  | Typical Use              |
| -------------------- | ------------- | ---------------- | ------------------------ |
| Fixed Window Counter | No            | Coarse           | Simple API throttling    |
| Sliding Window Log   | No            | Precise          | Accurate limit checks    |
| Token Bucket         | Yes           | Smooth + Burst   | Flexible API rate limit  |
| Leaky Bucket         | No            | Smooth + Shaping | Traffic shaping, routers |
✅ Trade-offs:

Sliding Log: high memory for lots of requests.

Token/Leaky: constant memory, more production-friendly.
 */