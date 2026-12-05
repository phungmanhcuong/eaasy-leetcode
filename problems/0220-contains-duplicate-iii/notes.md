## The task

Decide whether an array has two different indices `i`, `j` with `|i − j| ≤ indexDiff` and
`|nums[i] − nums[j]| ≤ valueDiff`.

## Background

Problem 219 kept a **window of the last k values** and asked "is the new value in it?". Now the question is "is
there a value in the window **within distance t** of the new value?" A hash set cannot answer a nearness query.
Two structures can.

**1. An ordered set.** Keep the window's values sorted. For a new value `x`, find the smallest window value that
is `≥ x − t` (a lower-bound query); if it exists and is `≤ x + t`, a partner is found. With a balanced search
tree (`TreeSet` in Java) insert, delete and the query are O(log k). Python has no built-in balanced tree; a
sorted list with `bisect` gives O(log k) search but O(k) insertion and removal.

**2. Buckets (the pigeonhole idea of problem 164).** Cut the number line into buckets of width `t + 1`:

```text
bucket id = floor(x / (t + 1))
```

- Two values in the **same** bucket differ by at most `t`: an immediate hit.
- Two values within `t` of each other lie in the same or in **adjacent** buckets.

So for a new value only three buckets need to be looked at: its own, and its two neighbours (where the actual
difference must be checked). And since a second value in a bucket would have ended the search, **each bucket
holds at most one value** of the window: a hash map `bucket id → value` is the whole structure. Insert, delete
and query are O(1); the algorithm is linear.

**Details that break implementations.**

- **Negative numbers.** The bucket id must be the *floor* of the division. Java's `/` truncates towards zero
  (`−3 / 5 = 0`), which would put −3 and 3 in the same bucket; use `Math.floorDiv`. Python's `//` floors.
- **Width `t + 1`, not `t`.** A bucket of width `t + 1` holds the values `b·(t+1) … b·(t+1) + t`, whose largest
  difference is exactly `t`. With width `t`, a value of 0 for `t` would divide by zero.
- **Overflow.** Differences and `t + 1` can exceed 32 bits; use 64-bit arithmetic.
- **The window.** After handling index `i`, remove the value at index `i − indexDiff`, so that the window holds
  the last `indexDiff` values for the next index.

## Approaches

### 1. Sliding window of buckets of width valueDiff + 1

**Complexity.** O(n) time, O(min(n, indexDiff)) space.

**Choose it when** asked this question; it is the intended linear solution.

<!-- code: buckets -->

### 2. Sliding window kept in sorted order, binary search for a near value

**Complexity.** Java `TreeSet`: O(n log k). Python sorted list: O(log k) search, O(k) shifting per update, which
is fast in practice but O(n·k) in the worst case.

**Choose it when** an ordered container is at hand, or the query changes (nearest value, rank, count in a
range), which buckets cannot answer.

<!-- code: ordered_window -->

## The general form

*A sliding window that must answer order or nearness queries about its contents:*

| Query on the window | Structure |
|---|---|
| is `x` present (219) | hash set |
| is something within `t` of `x` (220) | buckets, or an ordered set |
| the maximum (239) | monotonic deque |
| the median (480) | two heaps with lazy deletion, or an ordered multiset |
| the k-th smallest, counts in a range | order-statistics tree / Fenwick tree over values |

## Edge cases

- `valueDiff = 0` (exact duplicates only).
- Negative values and values on both sides of zero.
- Values in adjacent buckets that are just too far apart.
- The partner sliding out of the window just before it would match.
- Extreme values whose difference overflows 32 bits.

## Related problems

- 219 Contains Duplicate II, 164 Maximum Gap, 239 Sliding Window Maximum, 480 Sliding Window Median.
