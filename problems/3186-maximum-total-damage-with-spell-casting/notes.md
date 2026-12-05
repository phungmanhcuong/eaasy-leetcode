## The task

Each spell has a damage value. If you cast a spell of damage `d`, you cannot cast any spell of damage `d − 2, d − 1, d + 1` or `d + 2`.
Return the largest total damage.

## Background

**Equal values go together.** Casting one spell of value `d` never blocks another spell of value `d`, so take all copies or none.

**Like House Robber on sorted values.** Sort the distinct values. For value `i`: either skip it, or take all its damage plus the best total
using only values more than 2 below it. A pointer finds that earlier value.

## Approaches

### 1. Group equal values (using one means using all its copies); sort the distinct values; best[i] = max(skip value i, take all its damage plus the best for values more than 2 below it)

**Complexity.** O(n log n).

<!-- code: value_dp -->

## The general form

See [problem 740](../0740-delete-and-earn/README.md): taking a value blocks nearby values: group equal values, then a House Robber DP on
the sorted values.

- 3186 Maximum Total Damage With Spell Casting.
- 740 Delete and Earn.

## Edge cases

- Values far apart (take everything).

## Related problems

- 740.
