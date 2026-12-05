## The task

One operation adds `k` to one number of `nums1` and subtracts `k` from another. Return the fewest operations to make
`nums1` equal to `nums2`, or −1.

## Background

**Each operation moves `k` from one place to another.** So:

- every difference `nums2[i] − nums1[i]` must be a multiple of `k`;
- the total amount going up must equal the total going down;
- each operation handles one `k` going up (and one going down), so the count is (total up) / `k`.

**`k = 0`:** nothing can change, so the arrays must already be equal.

## Approaches

### 1. Each operation moves k from one number to another; every difference must be a multiple of k, the ups must equal the downs, and the number of operations is the total going up divided by k

**Complexity.** O(n).

<!-- code: count_k_steps -->

## The general form

*Transfers between items: the total must balance, and each transfer moves a fixed amount.*

- 2541 Minimum Operations to Make Array Equal II.
- 2449 Minimum Number of Operations to Make Arrays Similar.

## Edge cases

- `k = 0`.
- A gap that is not a multiple of `k`.

## Related problems

- 2449.
