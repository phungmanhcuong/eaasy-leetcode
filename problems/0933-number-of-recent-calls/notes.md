## The task

`ping(t)` records a request at time `t` (milliseconds, strictly increasing over the calls) and returns the
number of requests in the last 3,000 ms, i.e. in `[t − 3000, t]`.

## Background

**A sliding window over time.** Because timestamps arrive in increasing order, the requests inside the
window always form a **contiguous suffix** of the history. A queue holds exactly that suffix:

```text
append t;   while front < t − 3000: pop front;   answer = size
```

A timestamp that leaves the window can never return (the window only moves forward): each request is
enqueued once and dequeued at most once, **amortised O(1)**. Memory is bounded by the largest number of
requests in any 3,000 ms span.

**Inclusive boundary.** `t − 3000` itself still counts: remove only values strictly smaller.

**Alternative: keep everything, search the boundary.** The history is sorted, so the first index inside the
window is found by binary search: O(log n) per call, O(n) memory. Useful when queries can ask about arbitrary
earlier windows, not only the latest.

**The pattern** *"monotone stream + fixed look-back window = queue with eviction from the front"* underlies
362 (hit counter), 346 (moving average), 239 (sliding-window maximum, with a monotonic deque), 1438, and
rate limiters.

## Approaches

### 1. Queue of timestamps: append the new one, drop those older than t - 3000

**Complexity.** Amortised O(1) per call.

**Choose it when** asked this question.

<!-- code: queue_of_timestamps -->

### 2. Keep every timestamp and binary-search the first one inside the window

**Complexity.** O(log n) per call, O(n) memory.

<!-- code: binary_search_in_log -->

## The general form

*Counts or aggregates over the most recent window of a stream:*

- 933 Number of Recent Calls.
- 362 Design Hit Counter, 346 Moving Average from Data Stream.
- 239 Sliding Window Maximum.
- 1352 Product of the Last K Numbers.
- 359 Logger Rate Limiter.

## Edge cases

- A request exactly 3,000 ms old (counted).
- Long gaps (the queue empties down to the new request).
- The first call.

## Related problems

- 362 Design Hit Counter, 346, 239 Sliding Window Maximum.
