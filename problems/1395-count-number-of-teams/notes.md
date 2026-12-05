## The task

Soldiers stand in a line with different ratings. A team is three soldiers `i < j < k` whose ratings go
strictly up (`a < b < c`) or strictly down. Count the teams.

## Background

**Fix the middle soldier.** For soldier `j`, an increasing team needs a smaller soldier on the left and a
larger one on the right. Any choice of each works, so the number of such teams is

```text
(smaller on the left) × (larger on the right)
```

and decreasing teams are `(larger on the left) × (smaller on the right)`. Add both over all `j`.

Counting left and right for each `j` takes O(n): O(n²) total, instead of O(n³) for trying all triples.

**Faster:** with a Fenwick tree the left and right counts take O(log n) each: O(n log n).

**Related "fix the middle" counting problems:** 2001, 1534, 2179 (good triplets: the same idea with two
arrays), 456 (132 pattern).

## Approaches

### 1. For each middle soldier count smaller and larger soldiers on each side; increasing teams = left smaller * right larger, decreasing = left larger * right smaller

**Complexity.** O(n²) time, O(1) space.

<!-- code: middle_soldier -->

## The general form

*Count triples by fixing the middle element and multiplying the choices on each side.*

- 1395 Count Number of Teams.
- 2179 Count Good Triplets in an Array.
- 456 132 Pattern.

## Edge cases

- Fewer than three soldiers in order (0).
- Fully increasing or decreasing lines.

## Related problems

- 2179, 456.
