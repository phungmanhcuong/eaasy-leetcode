## The task

Given a set of distinct digits from `1` to `9` (each usable any number of times), count the positive integers
`≤ n` that can be written using only those digits.

## Background

`n` can be 10⁹: enumeration is out. This is the simplest **digit DP**: count numbers by comparing them with
`n` position by position.

**Part 1: fewer digits than `n`.** Any such number is automatically smaller. With `d` allowed digits there are
`d^l` numbers of length `l` (no leading-zero issue: 0 is not an allowed digit):

```text
Σ d^l   for l = 1 … len(n) − 1
```

**Part 2: the same number of digits.** Walk through the digits of `n` from the most significant, maintaining
"the prefix chosen so far is **equal** to `n`'s prefix" (the *tight* condition). At position `i`:

- every allowed digit **smaller** than `n[i]` makes the number smaller whatever follows:
  add `(count of such digits) · d^(remaining positions)`;
- if `n[i]` itself is an allowed digit, the prefix stays tight: go on to the next position;
- if it is not, no further number can keep the prefix: stop.

If the walk reaches the end, `n` itself is writable: add 1.

**The digit-DP template.** State = *(position, is the prefix still tight?)*, sometimes plus a problem-specific
summary (digit sum, last digit, set of digits used, "has the number started"). The count below a non-tight
prefix does not depend on the prefix: that is what makes the state small. The same scheme solves 233 (number
of digit one), 357 / 1012 (distinct digits), 600 (no consecutive ones), 2376, 2719.

**From-the-right formulation.** `tight[i]` = number of ways to fill positions `i …` without exceeding
`n[i …]`; `tight[i] = Σ (free if digit < n[i]) + (tight[i+1] if digit == n[i])`. Same arithmetic, organised as
a table.

## Approaches

### 1. Count the shorter numbers by powers; for the same length walk n's digits, counting smaller choices while the prefix stays equal

**Complexity.** O(len(n) · |digits|) time.

**Choose it when** asked this question.

<!-- code: count_by_prefix -->

### 2. DP from the last digit: ways to fill the suffix so that it does not exceed n's suffix

**Complexity.** The same.

**Choose it when** practising the table form of digit DP.

<!-- code: digit_dp_from_the_right -->

## The general form

*Count integers in [1, n] with a digit property: position by position with a "tight" flag.*

| Problem | Extra state besides position and tightness |
|---|---|
| 902 Numbers At Most N Given Digit Set | none |
| 233 Number of Digit One | count of ones so far |
| 357 / 1012 Numbers with unique / repeated digits | set of used digits |
| 600 Non-negative Integers without Consecutive Ones | the previous bit |
| 2719 Count of Integers | digit sum |
| 788 Rotated Digits | has a changing digit been used |

## Edge cases

- `n` itself writable with the digits (+1).
- A digit of `n` that is not allowed (the same-length walk stops there).
- All allowed digits larger than `n`'s first digit (only shorter numbers count).
- A single allowed digit.

## Related problems

- 233 Number of Digit One, 1012 Numbers With Repeated Digits, 600, 2376.
