package DesignDataStructures.RateLimiter;

import java.util.LinkedList;
import java.util.Queue;

/*
Clarify
Allow N requests in a rolling window (e.g., 100 requests in the past 60 seconds) — more accurate than fixed window.

Solves burstiness problem.

Slightly heavier because it tracks timestamps of all recent requests.

✅ Core Idea
Maintain a queue/list of timestamps of requests.

On each new request:

Remove timestamps older than (now - windowSize).

If queue size < limit → allow + add timestamp.

Else → reject.


 */
public class SlidingWindowLog {
    private final int maxRequest;
    private final long windowSizeMillis;
    private final Queue<Long> requestTimeStamps;

    public SlidingWindowLog(int maxRequest, long windowSizeMillis) {
        this.maxRequest = maxRequest;
        this.windowSizeMillis = windowSizeMillis;
        this.requestTimeStamps = new LinkedList<>();
    }
    public synchronized boolean allowRequest(){
        long now = System.currentTimeMillis();

        while(!requestTimeStamps.isEmpty() && now -requestTimeStamps.peek()>windowSizeMillis){
            requestTimeStamps.poll();
        }

        if(requestTimeStamps.size()< maxRequest){
            requestTimeStamps.offer(now);
            return true;
        }else{
            return false;
        }
    }
}
/*
How to Explain
🗣️ “This Sliding Window Log keeps a queue of timestamps for each request.
When a new request comes in, I purge all timestamps outside the window.
If the remaining count is below the limit, I allow the request.
This is more accurate than the fixed window but uses more memory — up to N timestamps per client.”

⏱️ Time: O(1) amortized (because old timestamps are pruned)
📦 Space: O(N)

✅ Trade-Off:

Precise control but linear space per client → not ideal for very high traffic.
 */
