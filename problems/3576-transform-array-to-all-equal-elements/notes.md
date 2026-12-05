## The task

The array holds only 1 and −1. One operation multiplies two neighbouring numbers by −1. Can all numbers become equal with at most `k` operations?

## Background

**Fix numbers from the left.** Choose the target (all 1 or all −1). Going left to right, the only operation that can still change `a[i]` without
undoing earlier work is the one on `(i, i + 1)`. So flip there whenever `a[i]` is wrong. In the end, the last number must be right too.

Each pair is flipped at most once (flipping twice does nothing), so this is the fewest flips for that target.

## Approaches

### 1. Try making everything 1, then everything -1; going left to right, whenever a number is wrong, flip it together with the next one; it works if the last number ends right and the flips fit within k

**Complexity.** O(n).

<!-- code: push_flips_right -->

## The general form

*Operations on neighbouring pairs: fix from the left; each position has only one operation left that can change it.*

- 3576 Transform Array to All Equal Elements.
- 995 Minimum Number of K Consecutive Bit Flips.

## Edge cases

- Already all equal (0 operations).

## Related problems

- 995.
