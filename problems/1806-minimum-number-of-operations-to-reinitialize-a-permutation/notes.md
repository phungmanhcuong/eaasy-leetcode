## The task

Start with `perm = [0, 1, …, n − 1]` (`n` even). One operation builds `arr` with `arr[i] = perm[i/2]` for even `i`
and `arr[i] = perm[n/2 + (i−1)/2]` for odd `i`, then sets `perm = arr`. How many operations until `perm` is back
to the start?

## Background

**Simulating the whole array works** (O(n) per step, a few hundred steps).

**Faster: follow one value.** The operation moves the value at index `p` to `2p` if `p < n/2`, and to
`2(p − n/2) + 1` otherwise. (Equivalently, `p → 2p mod (n − 1)` for the middle values.) The position of value 1
takes the longest to come back, and every other value is back by then. So follow index 1 until it returns.

## Approaches

### 1. Every position returns home at the same time as position 1 (they all move in one cycle structure whose longest cycle contains 1); follow index 1 until it comes back

**Complexity.** O(n) time, O(1) space.

<!-- code: track_position_one -->

## The general form

*How many times must a shuffle be repeated: follow a position until it returns (the cycle length).*

- 1806 Minimum Number of Operations to Reinitialize a Permutation.
- 1470 Shuffle the Array.

## Edge cases

- `n = 2` (1 step).

## Related problems

- 1470.
