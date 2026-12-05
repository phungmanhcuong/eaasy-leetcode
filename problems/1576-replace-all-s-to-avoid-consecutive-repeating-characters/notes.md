## The task

Replace every `?` by a lowercase letter so that no two neighbouring characters are equal. (The other letters
already have no equal neighbours.) Return any such string.

## Background

**Three letters are always enough.** A `?` has at most two neighbours, which can block at most two letters.
So one of `a`, `b`, `c` always works. Fill from left to right: the left neighbour is already final, and if the
right neighbour is still `?`, it will be chosen to fit later.

**Checking.** Many answers work: the tests check the rules, not one fixed string.

## Approaches

### 1. Fill each '?' from left to right with one of 'a', 'b', 'c' that differs from both neighbours

**Complexity.** O(n).

<!-- code: one_of_three -->

## The general form

*Fill blanks so neighbours differ: with more choices than neighbours, greedy always works.*

- 1576 Replace All ?'s to Avoid Consecutive Repeating Characters.
- 1411 Number of Ways to Paint N × 3 Grid.

## Edge cases

- All `?`.
- A `?` between two equal letters.

## Related problems

- 1411.
