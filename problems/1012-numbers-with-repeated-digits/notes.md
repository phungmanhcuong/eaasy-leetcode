## The task

Count the positive integers `≤ n` that have **at least one repeated digit**.

## Background

**Count the complement.** "At least one repeated digit" is awkward; "all digits distinct" is a clean
combinatorial object:

```text
answer = n − (number of integers in [1, n] with all digits distinct)
```

**Counting numbers with distinct digits.**

*Shorter than `n`:* a number of length `l` has 9 choices for the first digit (no zero) and then an ordered
choice of `l − 1` of the remaining 9 digits: `9 · P(9, l − 1)`.

*Same length as `n`:* walk the digits of `n` from the left, keeping the prefix equal to `n`'s (tight). At
position `i`, each **unused** digit smaller than `n[i]` (and non-zero at position 0) frees the rest: the
remaining `len − i − 1` positions are an ordered choice from the `10 − (i + 1)` unused digits:
`P(9 − i, len − i − 1)`. Then continue with `n[i]` itself, unless it is already used (the tight prefix
repeats a digit: stop).

**Off-by-one device.** Running the walk on `n + 1` counts numbers **strictly below** `n + 1`, i.e. `≤ n`,
without a separate "is `n` itself valid" check.

**The general digit-DP template.** State: *(position, mask of used digits, tight, started)*. `started`
distinguishes leading zeros (which are not digits of the number) from real zeros. Memoise only the
non-tight, started states. This version needs no combinatorial insight and adapts to almost any digit
property (see [problem 902](../0902-numbers-at-most-n-given-digit-set/README.md)).

## Approaches

### 1. Count the numbers with all digits distinct (shorter lengths by permutations, same length along the tight prefix) and subtract from n

**Complexity.** O(log² n) time.

**Choose it when** asked this question.

<!-- code: count_distinct_digit_numbers -->

### 2. Digit DP over (position, set of used digits, tight, started) counting the numbers without a repeated digit

**Complexity.** O(10 · 2¹⁰ · log n) time.

**Choose it when** the generic template is preferred.

<!-- code: digit_dp_with_mask -->

## The general form

See the table in [problem 902](../0902-numbers-at-most-n-given-digit-set/README.md).

- 1012 Numbers With Repeated Digits (complement of distinct digits).
- 357 Count Numbers with Unique Digits (all lengths up to n digits).
- 2376 Count Special Integers (the complement itself).
- 233 Number of Digit One, 600 Non-negative Integers without Consecutive Ones.

## Edge cases

- `n < 11` (0).
- `n` whose own digits repeat (the tight walk stops early).
- `n` with all digits distinct (`n` itself is in the complement).
- Powers of ten.

## Related problems

- 2376 Count Special Integers, 357, 902, 233.
