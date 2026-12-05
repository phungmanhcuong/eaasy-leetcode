## The task

The array has positive numbers and −1s. For each −1, let `k` be its place in the current run of −1s (1 for the first, 2 for
the second, …). Report the `k`-th most recent positive number seen so far, or −1 if there are fewer than `k`.

## Background

**Just keep a list** of the positive numbers in the order seen, and a counter for the current run of −1s. The `k`-th most recent
number is `k` places from the end of the list. A positive number resets the counter.

## Approaches

### 1. Keep the positive numbers seen so far; for each run of -1, the k-th -1 in the run looks k places back from the end of that list (or -1 if there are not enough)

**Complexity.** O(n).

<!-- code: seen_list -->

## The general form

*Simulate with a list and a counter.*

- 2899 Last Visited Integers.
- 1598 Crawler Log Folder.

## Edge cases

- A run longer than the list (−1).

## Related problems

- 1598.
