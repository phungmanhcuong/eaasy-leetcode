## The task

Dominoes stand in a row; domino `i` shows `tops[i]` above and `bottoms[i]` below. Rotating a domino swaps
its two values. Return the minimum number of rotations that make **all top values equal or all bottom values
equal**, or −1.

## Background

**Only two candidate values.** Whatever the common value `v` is, the **first** domino must carry it: `v` is
`tops[0]` or `bottoms[0]`. No need to try all six values.

**Cost for a candidate `v`.** If some domino has `v` on neither half: impossible. Otherwise

```text
rotations for the top row    = number of dominoes with tops[i] ≠ v
rotations for the bottom row = number of dominoes with bottoms[i] ≠ v
```

Take the smaller. The answer is the minimum over the two candidates.

**Counting formulation.** For each value `v` count the dominoes having it on top, on the bottom, and on both
halves. By inclusion-exclusion, `top + bottom − both` dominoes carry `v`; if that equals `n`, the cheapest
plan completes the row that already has more copies: `n − max(top, bottom)`. At most one or two values can
qualify, and any qualifying value gives the same minimum unless two values both cover all dominoes (then
every domino is `{a, b}` and both give the same answer by symmetry).

**Pattern: shrink the candidate set with a necessary condition** ("the answer must appear in the first
element") before doing any real work: 1247, 2244-style counting, 1010-style remainders, 134 (gas station).

## Approaches

### 1. The common value must be tops[0] or bottoms[0]: for each, count the rotations for a full top row and for a full bottom row

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: two_candidates -->

### 2. For each value 1..6 count its occurrences on top, on the bottom and on both sides

**Complexity.** O(n) time, O(1) space.

<!-- code: count_per_value -->

## The general form

*Make all elements equal by a local operation: few candidate targets, cost by counting.*

- 1007 Minimum Domino Rotations For Equal Row.
- 462 Minimum Moves to Equal Array Elements II (target = median).
- 1247 Minimum Swaps to Make Strings Equal.
- 2033 Minimum Operations to Make a Uni-Value Grid.
- 1758 Minimum Changes To Make Alternating Binary String (two candidate patterns).

## Edge cases

- Already uniform in one row (0).
- A domino lacking both candidates (−1).
- Dominoes with the same value on both halves (never need a rotation).
- A single domino.

## Related problems

- 1247, 1758, 462.
