## The task

For each prefix of the digit string `word`, mark 1 if it is divisible by `m`, else 0.

## Background

**The prefixes are huge numbers,** so keep only their remainder. Adding a digit `d` turns the prefix `P` into `10P + d`, so
the new remainder is `(old remainder · 10 + d) mod m`.

## Approaches

### 1. Read the digits left to right keeping only the remainder mod m (new remainder = old * 10 + digit, mod m); mark 1 when it is 0

**Complexity.** O(n).

<!-- code: running_remainder -->

## The general form

*Divisibility of long digit strings: carry only the remainder.*

- 2575 Find the Divisibility Array of a String.
- 1018 Binary Prefix Divisible By 5.

## Edge cases

- Leading zeros.

## Related problems

- 1018.
