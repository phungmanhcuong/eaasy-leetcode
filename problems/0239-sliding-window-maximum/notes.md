## The task

A window of size `k` slides over an array from left to right, one position at a time. Return the maximum of each
window.

## Background

Recomputing each window's maximum costs O(n·k). The window changes by one element at each end, so the question
is how to keep "the maximum" up to date under **add at the right, remove at the left**. Removal is the hard
part: when the current maximum leaves, the next one must already be known.

**The monotonic deque: keep only the candidates.** An element `a` in the window is useless once a **later**
element `b ≥ a` is in the window: `b` is at least as large and stays longer, so `a` can never again be the
maximum. Throw such elements away as soon as they become useless. What remains has **strictly falling values
from the oldest to the newest**, so:

- the front is the maximum of the window;
- a new element first removes everything smaller or equal from the back, then is appended;
- when the window moves, the front is dropped if its index has left the window.

The deque stores **indices**, so that "has it left the window?" can be tested. Each index is added once and
removed at most once: O(n) in total, although the inner `while` can pop many elements at one step (amortised
analysis, as in problem 84).

This structure, a queue that also reports its maximum (or minimum) in O(1), is used to speed up dynamic
programs whose transition takes "the best of the last k values" (1696 Jump Game VI, 1425 Constrained Subsequence
Sum) and for shortest subarrays over prefix sums (862).

**A heap with lazy deletion.** A max-heap gives the maximum but cannot remove an arbitrary element. As in
problem 218, do not remove: store (value, index) pairs, and before reading the top, pop it while its index lies
outside the window. O(n log n); it needs no insight beyond "stale entries only matter at the top".

**Blocks.** Cut the array into blocks of length `k`. Any window covers a suffix of one block and a prefix of the
next. Precompute, inside each block, the running maximum from its left end and from its right end; a window's
maximum is the larger of two table entries. O(n), no dynamic structure at all, and each window is answered
independently (useful for random-access queries with a fixed `k`).

## Approaches

### 1. Deque of indices with falling values

**Complexity.** O(n) time, O(k) space.

**Choose it when** asked this question.

<!-- code: monotonic_deque -->

### 2. Max-heap with lazy removal of indices that left the window

**Complexity.** O(n log n) time, O(n) space (stale entries can stay in the heap).

**Choose it when** the deque argument is not at hand; simple and robust.

<!-- code: heap_lazy -->

### 3. Blocks of size k: prefix maxima and suffix maxima inside each block

**Complexity.** O(n) time and space.

**Choose it when** windows must be answered in arbitrary order, or to avoid any queue.

<!-- code: blocks -->

## The general form

See the table in [problem 220](../0220-contains-duplicate-iii/README.md) for sliding windows that answer a query
about their contents. The monotonic deque in other roles:

- 239 Sliding Window Maximum; 1438 Longest Continuous Subarray With Absolute Diff ≤ Limit (a max-deque and a
  min-deque).
- 862 Shortest Subarray with Sum at Least K (deque over prefix sums).
- 1696 Jump Game VI, 1425 Constrained Subsequence Sum, 1499 Max Value of Equation: DP with a window maximum.
- 84 / 42 / 739: the stack version (no removal from the front).

## Edge cases

- `k = 1` (the output is the input) and `k = n` (one value).
- Strictly falling input (the front leaves at every step).
- Equal values (pop on `<=` or `<`; both are correct, `<=` keeps the deque shorter).
- The maximum sitting exactly on the edge that leaves.

## Related problems

- 84 Largest Rectangle in Histogram, 862 Shortest Subarray with Sum at Least K, 1438, 1696 Jump Game VI,
  480 Sliding Window Median.
