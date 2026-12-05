## The task

Like [3875](../3875-construct-uniform-parity-array-i/), but `nums1[i] − nums1[j]` is allowed only when it is at least 1 (so `nums1[j]` must be smaller).
Can all of `nums2` share a parity?

## Background

**All even?** An odd number stays odd unless it subtracts a smaller odd number. The smallest odd number has none, so all-even works only when there
are no odd numbers.

**All odd?** An even number becomes odd by subtracting a smaller odd number. That works for every even number exactly when the smallest odd number is
below the smallest even number.

## Approaches

### 1. All-even needs a smaller odd number for every odd number, which fails for the smallest odd one, so it works only with no odd numbers; all-odd needs a smaller odd number for every even number, which holds when the smallest odd number is below the smallest even one

**Complexity.** O(n).

<!-- code: smallest_odd_first -->

## The general form

*Parity puzzles with an order rule: look at the smallest number of each parity.*

- 3876 Construct Uniform Parity Array II.
- 3875 Construct Uniform Parity Array I.

## Edge cases

- Only one parity present (yes).

## Related problems

- 3875.
