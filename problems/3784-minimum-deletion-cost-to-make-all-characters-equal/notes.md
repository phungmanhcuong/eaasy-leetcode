## The task

Deleting `s[i]` costs `cost[i]`. Delete letters (not all of them) so that every remaining letter is the same. Return the least cost.

## Background

**Choose which letter stays.** Every other letter must be deleted, costing the total minus the cost of the kept letter's copies. Keep the letter whose
copies cost the most.

## Approaches

### 1. Exactly one letter survives; deleting everything else costs the total minus the cost of that letter's copies, so keep the letter whose copies cost the most

**Complexity.** O(n).

<!-- code: keep_costliest_letter -->

## The general form

*"Keep one group, delete the rest": total minus the best group.*

- 3784 Minimum Deletion Cost to Make All Characters Equal.
- 1578 Minimum Time to Make Rope Colorful.

## Edge cases

- Already one letter (0).

## Related problems

- 1578.
