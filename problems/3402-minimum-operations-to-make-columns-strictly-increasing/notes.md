## The task

One operation adds 1 to a cell. Make every column strictly increasing from top to bottom. Return the fewest operations.

## Background

**Raise each cell only as much as needed.** Going down a column, a cell must be at least one more than the (possibly raised) cell above it. Raising
it any higher would only force the cells below to be higher too.

## Approaches

### 1. Go down each column; each cell must be at least one more than the cell above, so raise it to that value if it is lower and count the steps

**Complexity.** O(m · n).

<!-- code: raise_as_needed -->

## The general form

*Make a sequence strictly increasing with +1 steps: raise each item to `max(itself, previous + 1)`.*

- 3402 Minimum Operations to Make Columns Strictly Increasing.
- 1827 Minimum Operations to Make the Array Increasing.

## Edge cases

- A column that is already increasing (0 steps).

## Related problems

- 1827.
