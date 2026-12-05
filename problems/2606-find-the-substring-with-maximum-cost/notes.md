## The task

Each letter has a value: its value from `vals` if it is listed in `chars`, otherwise its place in the alphabet (a = 1, …,
z = 26). The cost of a substring is the sum of its letters' values (the empty substring costs 0). Return the largest cost.

## Background

**Turn letters into numbers, then find the best subarray sum.** That is Kadane's algorithm: keep the best sum ending at the
current letter, restarting when it drops below 0.

## Approaches

### 1. Give every letter its value (from the table, or its alphabet position); the answer is the best substring sum, or 0 for the empty substring: Kadane's algorithm

**Complexity.** O(n).

<!-- code: kadane_values -->

## The general form

See [problem 53](../0053-maximum-subarray/README.md): best substring score = maximum subarray on the mapped values.

- 2606 Find the Substring With Maximum Cost.
- 53 Maximum Subarray.

## Edge cases

- All values negative (0).

## Related problems

- 53.
