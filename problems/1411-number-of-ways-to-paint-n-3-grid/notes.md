## The task

Paint an `n × 3` grid with three colours so that no two cells sharing a side have the same colour. Count the
ways modulo 10⁹ + 7.

## Background

**A row has only 12 valid colourings, of two kinds.**

- **"ABA"** (two colours, the outer cells equal): 6 rows.
- **"ABC"** (three different colours): 6 rows.

**What fits below each kind?** Checking all pairs of rows gives:

| Row above | ABA rows that fit | ABC rows that fit |
|---|---|---|
| ABA | 3 | 2 |
| ABC | 2 | 2 |

So with `aba` and `abc` = counts of colourings ending with each kind:

```text
aba' = 3 · aba + 2 · abc
abc' = 2 · aba + 2 · abc
```

Start with 6 and 6 for one row. O(n).

**More general method:** treat every valid row as a state and count transitions between states (the same as
[problem 1349](../1349-maximum-students-taking-exam/README.md) and 1931). Grouping rows by kind just
shrinks 12 states to 2.

## Approaches

### 1. Each row is either 'ABA' (two colours) or 'ABC' (three colours); count how many rows of each type can follow each type

**Complexity.** O(n) time, O(1) space.

<!-- code: two_pattern_types -->

## The general form

*Count grid colourings row by row: states = row patterns.*

- 1411 Number of Ways to Paint N × 3 Grid.
- 1931 Painting a Grid With Three Different Colors.
- 1220 Count Vowels Permutation.

## Edge cases

- One row (12).
- Large `n` (the modulus).

## Related problems

- 1931, 1220.
