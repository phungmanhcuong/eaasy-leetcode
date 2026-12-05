## The task

Repeatedly choose **any two** stones and smash them: equal stones vanish, otherwise the heavier one keeps
the difference. Return the smallest possible weight of the last remaining stone (0 if none).

## Background

**Unroll the smashing into signs.** Every smash replaces `x` and `y` by `x − y`. Expanding all the
operations, the final stone is a signed sum of the original weights:

```text
result = ± s₁ ± s₂ ± … ± s_n        (some stones count positively, the others negatively)
```

and conversely every assignment of signs with a non-negative total can be realised by a sequence of
smashes. So the problem is: **split the stones into two groups whose sums are as close as possible**;
the answer is the difference.

**Subset-sum DP.** Let `S` be the total. If one group sums to `x`, the difference is `S − 2x`. Find the
largest reachable subset sum `x ≤ S / 2`:

```text
reachable[0] = true
for each stone s:  for x from S/2 down to s:  reachable[x] |= reachable[x − s]
```

The downward loop keeps each stone to a single use (0/1 knapsack). With `S ≤ 3000` this is tiny.

**Bitset form.** The table is a bit vector and one stone is a shift-or: `bits |= bits << s`. In Python an
arbitrary-precision integer does this in one line.

**Contrast with 1046**, where the two heaviest stones *must* be chosen (pure simulation with a heap). Here
the freedom of choice turns the question into an optimisation.

**The same reduction** ("signs ± on every element") is 494 (target sum), 416 (can the difference be 0?),
2035 (equal group sizes), 956 (tallest billboard, with unused elements).

## Approaches

### 1. The result is |sum(A) - sum(B)| for some split into two groups: find the reachable subset sum closest to half of the total

**Complexity.** O(n · S) time (bitset: O(n · S / word)), O(S) space.

<!-- code: subset_sum_reachable -->

## The general form

*Assign + / − to every element (two groups): 0/1 knapsack on the reachable sums.*

- 1049 Last Stone Weight II (minimise the difference).
- 416 Partition Equal Subset Sum (difference 0?).
- 494 Target Sum (count the assignments).
- 2035 Partition Array Into Two Arrays to Minimize Sum Difference.
- 956 Tallest Billboard.

## Edge cases

- One stone (its weight).
- A perfect split (0).
- An odd total (at least 1).
- One stone heavier than all the others together.

## Related problems

- 416 Partition Equal Subset Sum, 494 Target Sum, 1046.
