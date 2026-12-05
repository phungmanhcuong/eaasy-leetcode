## The task

A number is *powerful* if it ends with the digits `s` and every one of its digits is at most `limit`. Count the powerful numbers from
`start` to `finish`.

## Background

**Count up to a bound, then subtract:** answer = `f(finish) − f(start − 1)`.

**What a powerful number looks like.** Some prefix, then `s`. So `f(x)` counts the prefixes (with leading zeros allowed) that keep the
number at most `x`, using only digits up to `limit`.

**Walk `x`'s prefix digits from the left.** At position `i` with digit `d`:

- Putting a **smaller** digit here (one of `0 … min(d − 1, limit)`) makes the number smaller than `x` whatever comes after, so every
  later prefix digit is free: add `min(d, limit + 1) · (limit + 1)^(digits left)`.
- Copying `d` is only allowed if `d ≤ limit`; otherwise stop.

If we copied the whole prefix, the number fits only if `s` is not bigger than `x`'s last digits.

## Approaches

### 1. A powerful number is (some prefix) followed by s, with every digit at most limit; count how many prefixes keep the number at most N by walking N's digits from the left; answer = count(finish) - count(start - 1)

**Complexity.** O(log finish).

<!-- code: count_prefixes -->

## The general form

See [problem 2719](../2719-count-of-integers/README.md): count numbers up to a bound with a digit rule: walk the bound's digits,
"smaller here, anything after".

- 2999 Count the Number of Powerful Integers.
- 2719 Count of Integers.

## Edge cases

- `s` longer than `finish` (0).
- A digit of the bound above `limit`.

## Related problems

- 2719.
