package DesignDataStructures.RateLimiter;
/*
Clarify
Allow up to N requests per fixed time window, e.g. 100 requests per second.

If limit exceeded → reject requests.

Simple but suffers from burstiness at window edges.

✅ Core Idea
Use a counter + timestamp.

If current time is still within window → increment count.

If count > limit → reject.

If window expired → reset counter.


 */
public class FixedWindowCounter {
    private final int maxRequest;
    private final long windowSizeMillis;
    private int requestCount;
    private long windowStart;


    public FixedWindowCounter(int maxRequest, long windowSizeMillis) {
        this.maxRequest = maxRequest;
        this.windowSizeMillis = windowSizeMillis;
        this.windowStart =System.currentTimeMillis();
        this.requestCount=0;
    }

    public synchronized boolean allowRequest(){
        long now = System.currentTimeMillis();
        if(now-windowStart>windowSizeMillis){
            windowStart = now;
            requestCount =0;
        }
        if(requestCount< maxRequest){
            requestCount++;
            return true ;//Allow
        }
        else{
            return false;
        }
    }
}
/*
*“This is a simple fixed window counter.
I store a counter for requests and a window start timestamp.
Each request checks:

If current time is within the window → increment count if under limit.

If window expired → reset counter.
It’s simple but has edge-case burstiness: users can double-burst at window edges.”*

⏱️ Time: O(1)
📦 Space: O(1)


 */
