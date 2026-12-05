## The task

Count the integers `x` with `0 ≤ x < 10ⁿ` whose decimal digits are all different (n from 0 to 8).

## Background

**Count instead of enumerating.** The numbers are grouped by their **number of digits**, and each group is
counted with the multiplication rule:

```text
length 1:  10 numbers (0 … 9)
length k ≥ 2:   9 choices for the first digit (1 … 9, no leading zero)
              × 9 choices for the second (0 … 9 except the first)
              × 8 for the third × 7 …                      = 9 · 9 · 8 · … · (11 − k)
```

The answer is the sum over lengths 1 … n (plus nothing else: 0 is counted in length 1). For n = 2:
`10 + 9·9 = 91`.

The running product makes this a loop: keep the count for the current length, multiply by the remaining number
of choices, add to the total.

**The leading zero** is the only subtlety: the first digit has 9 options, the second has 9 again (zero becomes
available, one digit is used), and from then on one fewer each time.

**Pigeonhole.** There are only 10 digits, so no number with more than 10 digits has all-different digits; for
n > 10 the count stops growing. (The constraint n ≤ 8 hides this, the loop bound makes it explicit.)

**Enumerating by backtracking** (choose a first digit, extend with unused digits, count every prefix) gives the
same number and shows *why* the formula holds: the search tree has 9 branches at the top, 9 on the next level,
then 8, 7, …; the formula is the count of its nodes. It visits every qualifying number (2.3 million for n = 8),
which is what the formula avoids.

**Beyond this problem.** Counting numbers up to an arbitrary bound `N` (not a power of ten) with a digit
condition needs **digit DP**: walk the digits of `N` from the most significant one, tracking "still equal to the
prefix of N" and the set of used digits (problems 2376, 1012, 902).

## Approaches

### 1. Count by length: 9 * 9 * 8 * ... choices for the digits

**Complexity.** O(min(n, 10)) time, O(1) space.

**Choose it when** asked this question.

<!-- code: combinatorics -->

### 2. Build the numbers digit by digit with a set of used digits, counting them

**Complexity.** Proportional to the answer (millions for n ≥ 7; marked slow).

**Choose it when** checking the formula, or when the numbers themselves are needed.

<!-- code: backtracking -->

## The general form

*Count numbers by a property of their digits:*

| Problem | Tool |
|---|---|
| 357 Count Numbers with Unique Digits (below 10ⁿ) | multiplication rule per length |
| 2376 Count Special Integers, 1012 Numbers With Repeated Digits (up to N) | digit DP with a used-digits mask |
| 902 Numbers At Most N Given Digit Set | digit DP, position by position |
| 233 Number of Digit One | contribution of each position |
| 60 Permutation Sequence | factorial counts to skip whole blocks |

## Edge cases

- n = 0 (only the number 0).
- n = 1 (all ten one-digit numbers, zero included).
- n above 10 would add nothing (not reachable with these constraints).

## Related problems

- 2376 Count Special Integers, 1012 Numbers With Repeated Digits, 233 Number of Digit One, 46 Permutations.
