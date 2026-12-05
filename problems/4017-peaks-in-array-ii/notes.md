## The task

A subarray of length at least 3 is a *peak subarray* if some index strictly inside it is bigger than both its neighbours. Handle two queries: count the
peak subarrays inside `nums[l..r]`, or change one number.

## Background

**Count each subarray once.** Give a peak subarray `[i, j]` to its leftmost peak `k` strictly inside it. Then:

- `j` can be anything from `k + 1` to `r`: `r − k` choices;
- `i` can be anything from the previous peak (or `l`) up to `k − 1`, so that no earlier peak is inside: `k − prev` choices.

So the answer is the sum over peaks `k` in `(l, r)` of `(k − prev) · (r − k)`.

**Splitting the sum.** `(k − prev) · (r − k) = r · (k − prev) − (k − prev) · k`. A segment tree over positions keeps, for each node: its first peak,
its last peak, the sum of `(k − prev)` over its later peaks, and the sum of `(k − prev) · k`. Joining two nodes only adds the gap between the left
node's last peak and the right node's first peak. The query treats the first peak separately with `prev = l`.

**Updates.** Changing `nums[x]` can only change whether `x − 1`, `x` or `x + 1` is a peak.

## Approaches

### 1. A subarray [i, j] counts when it holds a peak strictly inside; giving it to its leftmost inside peak k, i runs from the previous peak to k - 1 and j from k + 1 to r, so the answer is a sum over peaks of (k - prev) * (r - k); a segment tree over peak positions keeps first, last, sum of (k - prev) and sum of (k - prev) * k, and an update only changes three positions

**Complexity.** O((n + q) log n).

<!-- code: peak_segment_tree -->

## The general form

*Count subarrays containing at least one marked item, with updates: give each subarray to its first marked item, and keep the needed sums in a
segment tree.*

- 4017 Peaks in Array II.
- 3187 Peaks in Array.

## Edge cases

- Ranges shorter than 3 (0).
- A peak at the edge of the query range (it does not count: its neighbour is outside).

## Related problems

- 3187.
