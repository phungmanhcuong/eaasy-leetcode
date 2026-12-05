## The task

Split `nums` (at most 16 numbers) into `k` groups of equal size so that **no group contains the same value
twice**. A group's *incompatibility* is its largest value minus its smallest. Return the smallest possible
total, or −1 if it cannot be done.

## Background

**16 numbers: a bitmask can say which ones are used.** That is 2¹⁶ = 65,536 states.

**Step 1: the cost of every possible group.** For each set of exactly `n / k` positions, check that its values
are all different, and record `max − min`.

**Step 2: build the groups one at a time.** `best[used]` = the cheapest way to form groups that use exactly
those numbers. From a state, add one more valid group of unused numbers.

**Avoid counting the same split many times.** The groups have no order, so always let the next group contain
the **lowest unused number**. That alone cuts the work a lot.

**Size.** Small enough for 16 numbers in both languages (the Python version only builds groups that contain
the lowest unused number).

**Related bitmask DPs:** 1655, 698, 1723.

## Approaches

### 1. Precompute the cost of every valid group (right size, no repeated value); dp[used] = cheapest way to fill groups with those numbers; the next group always contains the lowest unused number

**Complexity.** O(2ⁿ · n) to price the groups, plus the subset steps of the DP.

<!-- code: mask_dp_groups -->

## The general form

*Split a small set into groups: bitmask DP, where the next group always takes the lowest free item.*

- 1681 Minimum Incompatibility.
- 698 Partition to K Equal Sum Subsets.
- 1655 Distribute Repeating Integers.

## Edge cases

- A value appearing more than `k` times (−1).
- Groups of size 1 (0).

## Related problems

- 698, 1655.
