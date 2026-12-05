## The task

Same as [problem 3180](../3180-maximum-total-reward-using-operations-i/README.md), with up to 5 · 10⁴ rewards of value up to 5 · 10⁴.

## Background

**The same idea, as a bitset.** Keep the reachable totals as bits of a big number. For each value `v`: take the bits below `v`, shift them
left by `v`, and OR them back in. A 64-bit word handles 64 totals at once, which makes this about 64 times faster.

Python's integers already work as bitsets. In Java, an array of `long` words does the same job.

## Approaches

### 1. Same as 3180, but keep the reachable totals as a bitset: for each value v, take the bits below v, shift them left by v and OR them in; whole 64-bit words are handled at once

**Complexity.** O(n · max / 64).

<!-- code: bitset_shift -->

## The general form

*Subset sums at scale: a bitset with shift-and-OR.*

- 3181 Maximum Total Reward Using Operations II.
- 416 Partition Equal Subset Sum.

## Edge cases

- Big values near the limit.

## Related problems

- 3180, 416.
