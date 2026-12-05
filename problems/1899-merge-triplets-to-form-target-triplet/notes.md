## The task

Merging two triplets takes the maximum in each position. Can you reach `target` by merging some of the triplets?

## Background

**A triplet with any value above the target can never be used**: the maximum would stay too big.

**All other triplets are safe to merge.** Merging them all never goes above the target. So the target is reachable
exactly when, for each of the three positions, some safe triplet has exactly the target's value there.

## Approaches

### 1. Ignore triplets with any value above the target; the target is reachable when the safe ones together reach each of its three values

**Complexity.** O(n).

<!-- code: safe_triplets -->

## The general form

*Combining by maximum: drop the items that overshoot, then use everything else.*

- 1899 Merge Triplets to Form Target Triplet.
- 1702 Maximum Binary String After Change.

## Edge cases

- Every triplet overshoots somewhere (false).

## Related problems

- 1702.
