## The task

The array is `1, 3, 5, …, 2n − 1`. One operation takes 1 from one element and adds 1 to another. Return the
fewest operations to make all elements equal.

## Background

**Everything must end at the average.** The total never changes, so every element ends at the average,
which is `n`.

**Count the moves of the lower half.** Each operation moves one unit from an element above `n` to one below
`n`. So the answer is how far the lower half is below `n`:

```text
(n − 1) + (n − 3) + (n − 5) + …   (positive terms only)  =  n² / 4, rounded down
```

## Approaches

### 1. The values 1, 3, 5, … all move to their average n; the moves needed add up to n * n / 4 (rounded down)

**Complexity.** O(1).

<!-- code: formula -->

## The general form

*Equalise values by moving units between them: everything goes to the average; count the shortfall of the
low side.*

- 1551 Minimum Operations to Make Array Equal.
- 453 Minimum Moves to Equal Array Elements.

## Edge cases

- `n = 1` (0).
- Even and odd `n`.

## Related problems

- 453.
