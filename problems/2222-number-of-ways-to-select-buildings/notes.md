## The task

A street has offices (`0`) and restaurants (`1`). Choose 3 buildings (in order along the street) so that no two
neighbours in the choice are of the same type. Count the ways.

## Background

**Only `010` and `101` are allowed.** Count by the middle building: a middle `0` pairs every `1` before it with every
`1` after it; a middle `1` does the same with `0`s. Keep counts of what was seen so far; "after" is the total minus that.

## Approaches

### 1. Valid picks are 010 or 101; for each building as the middle, multiply the opposite-type buildings before it by those after it

**Complexity.** O(n).

<!-- code: count_middle -->

## The general form

*Count triplets with a pattern: fix the middle, multiply counts on both sides.*

- 2222 Number of Ways to Select Buildings.
- 1395 Count Number of Teams.

## Edge cases

- Only one type (0).
- Large answers (64 bits).

## Related problems

- 1395.
