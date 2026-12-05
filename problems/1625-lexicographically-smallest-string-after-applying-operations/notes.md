## The task

A digit string `s` has even length. You may repeat two operations in any order: add `a` to every digit at an
odd index (wrapping 9 around to 0), or rotate the string right by `b` places. Return the smallest string you
can reach (in dictionary order).

## Background

**Very few strings can be reached.** Adding `a` ten times brings the digits back, so the odd positions can
only have 10 different "shifts"; the even positions can only change if a rotation moves them to odd places,
which again gives at most 10 shifts. Rotations give at most `n` positions. So there are at most about
`10 · 10 · n` reachable strings (a few thousand for `n = 100`).

**So explore them all.** A BFS (or DFS) from `s`, applying both operations to every string found, visits each
reachable string once. Keep the smallest.

**Faster ideas** exist (fix the rotation, then choose the best shifts directly), but exploring everything is
simple and fast enough.

## Approaches

### 1. Only a few strings can ever be reached (10 'add' amounts times n rotations); explore them all with a BFS and keep the smallest

**Complexity.** O(10 · n · n) roughly: at most 100 · n states, each costing O(n).

<!-- code: bfs_all_states -->

## The general form

*Smallest result reachable by repeated operations: when the state space is small, explore it all.*

- 1625 Lexicographically Smallest String After Applying Operations.
- 752 Open the Lock.

## Edge cases

- Rotation by an even `b` (even positions never change).
- An already smallest string.

## Related problems

- 752.
