## The task

`grid[a][b] = 1` means team `a` is stronger than team `b`. The rules are consistent (if `a` beats `b` and `b` beats `c`, then `a`
beats `c`). Return the champion: the team no one beats.

## Background

**The champion beats everyone.** So its row has `n − 1` ones. Find that row.

## Approaches

### 1. The champion is the team whose row says it beats every other team

**Complexity.** O(n²).

<!-- code: beats_everyone -->

## The general form

*Find the winner in a full results table: the row with all wins.*

- 2923 Find Champion I.
- 2924 Find Champion II.

## Edge cases

- Two teams.

## Related problems

- 2924.
