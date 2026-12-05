## The task

Find the `k`-th next larger arrangement of the digits of `num` (the `k`-th "wonderful" number). Return the
fewest neighbour swaps to turn `num` into it.

## Background

**Step 1: the target.** Apply [next permutation](../0031-next-permutation/README.md) `k` times (`k ≤ 1000`).

**Step 2: count swaps.** Build the target from left to right. For position `i`, take the **nearest** copy of the
needed digit and slide it left; each step is one swap. Using the nearest copy is optimal (equal digits never need
to cross each other).

## Approaches

### 1. Apply next-permutation k times to get the target; then build it from the original by bringing each needed digit forward with neighbour swaps, counting them

**Complexity.** O(k · n + n²).

<!-- code: next_perm_then_bubble -->

## The general form

*Neighbour swaps to reach a target order: bring each needed item forward from its nearest copy.*

- 1850 Minimum Adjacent Swaps to Reach the Kth Smallest Number.
- 31 Next Permutation.
- 1505 Minimum Possible Integer After at Most K Adjacent Swaps On Digits.

## Edge cases

- Repeated digits.
- Leading zeros.

## Related problems

- 31, 1505.
