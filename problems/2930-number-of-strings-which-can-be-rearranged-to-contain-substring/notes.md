## The task

Count the strings of length `n` (lowercase letters) whose letters can be rearranged to contain `"leet"`, modulo 10⁹ + 7.

## Background

**What "good" means.** The letters can be rearranged to contain `"leet"` exactly when the string has at least one `l`, at least two
`e`, and at least one `t`.

**Count the bad strings instead.** A string is bad if it breaks at least one rule:

- A: no `l` → `25ⁿ` strings.
- B: fewer than two `e` → zero `e` (`25ⁿ`) or exactly one (`n · 25ⁿ⁻¹`).
- C: no `t` → `25ⁿ`.

Strings that break two or three rules are counted more than once, so inclusion-exclusion adds and subtracts the overlaps (with 24
or 23 letters left). The answer is `26ⁿ − bad`.

## Approaches

### 1. A good string has at least one l, at least two e and at least one t; count all 26^n strings and remove the bad ones with inclusion-exclusion over the three conditions

**Complexity.** O(log n).

<!-- code: count_bad_strings -->

## The general form

*"Contains at least these letters": count the strings that miss something, with inclusion-exclusion.*

- 2930 Number of Strings Which Can Be Rearranged to Contain Substring.
- 2929 Distribute Candies Among Children II.

## Edge cases

- `n < 4` (0).

## Related problems

- 2929.
