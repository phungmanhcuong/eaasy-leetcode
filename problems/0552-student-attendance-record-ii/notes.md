## The task

Count the attendance records of length `n` (strings over `A`, `L`, `P`) that are eligible for an award: fewer
than two `A` in total and no three consecutive `L`. Return the count modulo 10⁹ + 7 (n up to 10⁵).

## Background

There are 3ⁿ records: enumeration is impossible. The count comes from the **validator's state**, identified in
[problem 551](../0551-student-attendance-record-i/README.md).

**1. DP over the states of the checker.** While reading a record, the checker remembers only

```text
a = number of absences so far (0 or 1)           l = current run of late days (0, 1 or 2)
```

Six states. Let `ways[a][l]` be the number of valid prefixes of the current length that leave the checker in
that state. Appending one more day:

```text
'P':  (a, l) → (a, 0)
'A':  (0, l) → (1, 0)            only if there was no absence yet
'L':  (a, l) → (a, l + 1)        only if l < 2
```

Start with the empty prefix in state (0, 0), apply the transitions `n` times, and add up all six states. O(n)
time, O(1) memory.

This is the general recipe for **counting strings accepted by a finite automaton**: one counter per state,
updated by the transition table. (Because the transitions are a fixed 6 × 6 matrix, the n-th step is a matrix
power: O(log n) with fast exponentiation, problem 509's technique.)

**2. A combinatorial decomposition.** First count records with **no absence**: strings over `{P, L}` without
`LLL`. Such a string ends with `P`, `PL` or `PLL` (or is all `L` with length < 3), giving a Tribonacci-style
recurrence

```text
f(k) = f(k−1) + f(k−2) + f(k−3),      f(0) = 1, f(1) = 2, f(2) = 4
```

A record with **exactly one absence** on day `i` consists of an absence-free valid record of length `i` before
it and one of length `n − 1 − i` after it, chosen independently (the `A` breaks any run of late days):

```text
answer = f(n) + Σ over i of  f(i) · f(n − 1 − i)
```

Two derivations of the same numbers: a good cross-check, and each is a pattern in its own right ("states of an
automaton" versus "split at the special element").

**Modulo.** Reduce after every addition; products of two reduced values need 64 bits before reduction.

## Approaches

### 1. DP over days with six states: (absences so far, current run of late days)

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: six_states -->

### 2. Count records without absences; a record with one absence is two such records around the A

**Complexity.** O(n) time, O(n) space.

**Choose it when** showing the combinatorial view.

<!-- code: split_at_the_absence -->

## The general form

See the linear-recurrence table in [problem 509](../0509-fibonacci-number/README.md). *Count strings of length
n that a small automaton accepts: one DP counter per automaton state.*

| Problem | States |
|---|---|
| 552 Student Attendance Record II | (absences, late run): 6 |
| 1220 Count Vowels Permutation | last vowel: 5 |
| 935 Knight Dialer | current key: 10 |
| 600 Non-negative Integers without Consecutive Ones | last bit, plus a "tight" flag (digit DP) |
| 790 Domino and Tromino Tiling | shape of the frontier: 3 |
| 1411 Number of Ways to Paint N × 3 Grid | pattern type of the last row: 2 |

## Edge cases

- n = 1 (all three records are valid).
- Small n, checkable by hand (2 → 8, 3 → 19).
- Large n (reduce modulo 10⁹ + 7 at every step).

## Related problems

- 551 Student Attendance Record I, 1220 Count Vowels Permutation, 935 Knight Dialer, 509 Fibonacci Number.
