## The task

Count the strings of length `n` over the vowels `a e i o u` that obey:

- `a` may only be followed by `e`;
- `e` may only be followed by `a` or `i`;
- `i` may **not** be followed by another `i`;
- `o` may only be followed by `i` or `u`;
- `u` may only be followed by `a`.

Answer modulo 10⁹ + 7.

## Background

**The rules only look one character back: DP on the last character.** Let `end[v]` be the number of valid
strings of the current length ending with vowel `v`. To extend by one character, add up the counts of the
vowels that may **precede** each vowel. Inverting the "may be followed by" rules:

| Ends with | May be preceded by |
|---|---|
| a | e, i, u |
| e | a, i |
| i | e, o |
| o | i |
| u | i, o |

```text
a' = e + i + u      e' = a + i      i' = e + o      o' = i      u' = i + o
```

Start with 1 for each vowel (length 1), apply `n − 1` times, sum.

**Inverting the rules is the step where mistakes happen.** Derive the table from the statement ("after `a`
comes `e`" means `e` gains from `a`), or simulate "push" style: distribute each count to its allowed
successors.

**It is a walk count in a 5-node graph.** With adjacency matrix `M`, the vector after `n − 1` steps is
`M^(n−1) · 1`; matrix exponentiation gives O(log n) for astronomically large `n`.

**Family** (see [problem 935](../0935-knight-dialer/README.md)): 935 (knight dialer), 552 (attendance
records), 790 (domino tiling), 1411 (painting a grid with three colours), 2318 (distinct roll sequences).

## Approaches

### 1. Keep, for each vowel, the number of valid strings ending with it; one step applies the follow rules

**Complexity.** O(n) time, O(1) space.

<!-- code: five_counters -->

## The general form

See [problem 935](../0935-knight-dialer/README.md): count sequences where each element restricts the next.

- 1220 Count Vowels Permutation.
- 935 Knight Dialer.
- 552 Student Attendance Record II.
- 1411 Number of Ways to Paint N × 3 Grid.
- 70 Climbing Stairs.

## Edge cases

- `n = 1` (5).
- `n = 2` (the number of allowed pairs: 10).
- Large `n` (the modulus).

## Related problems

- 935, 552, 1411.
