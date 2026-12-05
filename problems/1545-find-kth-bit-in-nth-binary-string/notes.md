## The task

Binary strings are built like this: `S1 = "0"`, and `Sn = S(n−1) + "1" + reverse(invert(S(n−1)))`. Return the
`k`-th bit of `Sn`.

## Background

**Do not build the string** (it has 2ⁿ − 1 bits). Use its shape instead. `Sn` has length `2ⁿ − 1` and its
middle position is `2ⁿ⁻¹`.

- `k` is the middle: the bit is `1`.
- `k` is in the left half: it is bit `k` of `S(n−1)`.
- `k` is in the right half: the right half is the left half reversed and inverted, so it is the **inverted**
  bit at the mirror position `2ⁿ − k`.

Repeat until `n = 1`, keeping track of how many times the answer was inverted.

## Approaches

### 1. The middle bit is 1; the left half is the previous string; a bit in the right half is the inverted mirror bit of the left half

**Complexity.** O(n) time, O(1) space.

<!-- code: fold_back -->

## The general form

*Strings built recursively from copies of themselves: follow the position back to a smaller copy.*

- 1545 Find Kth Bit in Nth Binary String.
- 779 K-th Symbol in Grammar.

## Edge cases

- `n = 1`.
- `k` exactly in the middle.

## Related problems

- 779.
