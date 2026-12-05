## The task

Remove exactly `n/2` numbers from each array. Put what is left of both into one set. Return the largest possible set size.

## Background

**Each array keeps `n/2` numbers.** To get many different values:

1. First keep the values that only this array has (up to `n/2` of them). Nobody else can supply those.
2. Fill any free spots with values both arrays have.

The total can never be more than `n` (that is all the numbers kept).

## Approaches

### 1. Each array keeps n/2 numbers; first keep values that only that array has (up to n/2), then fill the free spots with values both arrays have; the answer can never exceed n

**Complexity.** O(n).

<!-- code: unique_then_shared -->

## The general form

*Most different values from limited picks: use the values only you can give first, then the shared ones.*

- 3002 Maximum Size of a Set After Removals.
- 2215 Find the Difference of Two Arrays.

## Edge cases

- No shared values.

## Related problems

- 2215.
