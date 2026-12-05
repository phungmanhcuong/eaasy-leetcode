## The task

You may remove at most one element. Then count the split positions where the gcd of the left part equals the gcd of the right part. Return the largest
count.

## Background

**Small input.** With at most 1000 numbers, try every removal (and no removal). For each remaining array, prefix gcds and suffix gcds answer every split
in O(1), so each try costs O(n log V).

## Approaches

### 1. Try removing each element (or none); for the remaining array, build prefix and suffix gcds and count the split positions where they are equal

**Complexity.** O(n² log V).

<!-- code: remove_and_count -->

## The general form

*"Remove at most one element" with small n: try each removal with prefix and suffix summaries.*

- 4035 Maximum Valid Split Positions I.
- 4037 Maximum Valid Split Positions II.

## Edge cases

- Two numbers (removing one leaves no split).

## Related problems

- 4037.
