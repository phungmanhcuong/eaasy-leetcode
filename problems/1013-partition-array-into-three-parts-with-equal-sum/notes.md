## The task

Decide whether an array can be cut into **three non-empty contiguous parts** with equal sums.

## Background

**The target is forced.** Each part must sum to `total / 3`: if the total is not divisible by 3, the answer
is no.

**Greedy cuts.** Scan with a running sum; each time it reaches the target, close a part and reset.

- If the scan closes **exactly 3** parts, they cover the whole array (the last one ends at the end because
  the total is `3 · target`).
- If it closes **more than 3**, the target must be 0 (each part sums to `target` and the total is
  `3 · target`), and neighbouring zero-sum parts can be merged down to three.
- Fewer than 3: impossible.

So the test is `parts ≥ 3`.

**Why "as early as possible" is safe.** Closing a part at the first opportunity leaves the most room for the
remaining parts; if any valid cutting exists, the greedy finds at least as many parts.

**The trap: total 0.** Checking only "the prefix sums `target` and `2 · target` occur" is wrong when both are
0: `[1, −1, 1, −1]` has zero prefix sums at positions 2 and 4 only, giving two parts, not three. Counting
parts handles it.

**Equivalent formulation.** Find the first index where the prefix sum is `target`, then a **later** index
(not the last) where it is `2 · target`.

**Related splits.** 927 (three equal binary values), 548 (split with equal sums and removed separators), 416
(two subsets, not contiguous), 2270 (number of ways to split), 1712 (ways to split into three with ordered
sums).

## Approaches

### 1. The total must be divisible by 3; cut greedily whenever the running sum reaches a third and require at least three parts

**Complexity.** O(n) time, O(1) space.

<!-- code: count_parts -->

## The general form

See [problem 927](../0927-three-equal-parts/README.md): divide the total, locate the cuts, verify.

- 1013 Partition Array Into Three Parts With Equal Sum.
- 927 Three Equal Parts.
- 2270 Number of Ways to Split Array, 1712 Ways to Split Array Into Three Subarrays.
- 724 Find Pivot Index (left sum equals right sum).

## Edge cases

- Total not divisible by 3.
- Total 0 (count the parts; two zero prefixes are not enough).
- Negative targets.
- A third part that would be empty.

## Related problems

- 927 Three Equal Parts, 724 Find Pivot Index, 1712.
