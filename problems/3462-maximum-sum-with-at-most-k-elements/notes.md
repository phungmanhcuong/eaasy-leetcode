## The task

Pick at most `k` numbers from a grid, at most `limits[i]` from row `i`. Return the largest possible sum. (All numbers are 0 or more.)

## Background

**Per row, only the biggest numbers matter.** If you take some numbers from a row, taking its largest ones is never worse. So put the
`limits[i]` largest numbers of each row into one pool, then take the `k` largest of the pool.

## Approaches

### 1. From each row only its limits[i] largest numbers are ever worth taking; put those together and take the k largest

**Complexity.** O(mn log n).

<!-- code: best_of_each_row -->

## The general form

*Top `k` with a cap per group: cut each group to its cap first, then take the overall top `k`.*

- 3462 Maximum Sum With at Most K Elements.
- 1383 Maximum Performance of a Team.

## Edge cases

- `k = 0`.

## Related problems

- 1383.
