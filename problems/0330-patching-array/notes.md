## The task

A sorted array of positive integers and a number `n` are given. Add ("patch") as few numbers as possible to the
array so that **every** integer from 1 to `n` is the sum of some subset of the array. Return the number of
patches.

## Background

**The invariant: a covered prefix.** Suppose the numbers used so far can form every sum in `[1, miss)`, where
`miss` is the smallest sum not yet guaranteed. Adding one more number `x` makes every sum in `[x, x + miss)`
available as well (take `x` plus any old sum, or `x` alone).

- If `x ≤ miss`, the two ranges join without a gap: the covered prefix becomes `[1, miss + x)`.
- If `x > miss`, the value `miss` itself stays unreachable, whatever comes later (the array is sorted, later
  numbers are even larger).

**The greedy.**

```text
miss = 1
while miss ≤ n:
    if the next array number x ≤ miss:   use it:  miss += x
    else:                                patch:   add the number miss,  miss += miss
```

**Why patching with `miss` is the best possible patch.** Something must be added to make `miss` reachable, and
it has to be a number `≤ miss` (a larger one cannot help form `miss`). Among the numbers `≤ miss`, the value
`miss` extends the covered prefix the farthest: to `[1, 2·miss)`. Any other choice covers a subset of that. So
the greedy patch is never worse (an exchange argument), and each patch **doubles** the range: at most about
log₂ n patches are ever needed.

**Overflow.** `miss` can grow to nearly `2n`, beyond 32 bits when `n` is close to 2³¹ − 1: use 64-bit
arithmetic.

**The picture.** This is the "reachable range" reasoning of problem 55 (Jump Game) applied to sums: maintain the
frontier of what is covered and ask whether the next item connects to it. It also explains why the powers of two
1, 2, 4, 8, … are the most economical set for forming all sums: each new number doubles the range, which is
binary representation.

## Approaches

### 1. Keep the smallest sum that cannot be formed; extend it with the next number or patch with it

**Complexity.** O(m + log n) time for `m` array elements, O(1) space.

<!-- code: greedy_reach -->

## The general form

*Maintain the prefix of values that are reachable and extend it greedily:*

- 330 Patching Array (patch when the next number leaves a gap).
- 1798 Maximum Number of Consecutive Values You Can Make (the same invariant, no patching: stop at the gap).
- 2952 Minimum Number of Coins to be Added (the same problem with an unsorted input: sort first).
- 55 Jump Game, 45 Jump Game II, 1326 Minimum Number of Taps (reachable prefix of positions).
- 1024 Video Stitching (cover a range with the fewest intervals).

## Edge cases

- The array does not contain 1 (the first patch is 1).
- Numbers larger than `n` (they are never needed).
- `n` near the 32-bit limit (the frontier overflows an `int`).
- Nothing to patch.

## Related problems

- 1798 Maximum Number of Consecutive Values You Can Make, 2952 Minimum Number of Coins to be Added, 55 Jump Game,
  45 Jump Game II.
