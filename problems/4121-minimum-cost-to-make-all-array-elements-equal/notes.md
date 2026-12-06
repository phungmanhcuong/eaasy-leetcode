## The task

Two operations, both at an index `i` with `0 < i < n − 1`: set everything left of `i` to `nums[i]` (cost `i · nums[i]`), or set everything right of `i`
to `nums[i]` (cost `(n − i − 1) · nums[i]`). Return the cheapest way to make all numbers equal.

## Background

**The final value spreads from one run.** Operations only copy values, so the final value starts in some run of equal numbers `nums[l..r]`. Everything
left of the run is filled by one prefix operation at `l`, and everything right of it by one suffix operation at `r`. The cost is
`value · (l + (n − 1 − r))`, skipping a side that is empty. The longest run of a value is the cheapest, so only maximal runs matter.

**Which runs can act?** The operation index must be strictly inside the array, so a run made only of the first (or only of the last) number can never
spread. Using any other order or extra copies only costs more.

## Approaches

### 1. The final value must come from a run of equal numbers; spreading it costs (its value) times (number of positions to the left, if any are there) plus the same for the right, using the run's ends as the operation points; try every maximal run that can act (its ends must be inside the array, not at index 0 or n - 1)

**Complexity.** O(n).

<!-- code: best_run_to_spread -->

## The general form

*Copy operations to make everything equal: the final value spreads from one block; price each block.*

- 4121 Minimum Cost to Make All Array Elements Equal.
- 2712 Minimum Cost to Make All Characters Equal.

## Edge cases

- Already all equal (0).
- The first or last number alone cannot spread (it cannot be an operation index).

## Related problems

- 2712.
