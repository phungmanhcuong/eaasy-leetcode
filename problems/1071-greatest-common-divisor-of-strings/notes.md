## The task

A string `t` *divides* `s` if `s` is `t` repeated one or more times. Return the longest string that divides
both `str1` and `str2`, or `""`.

## Background

**The number analogy holds.** If `t` divides both strings, then `str1 = t^a` and `str2 = t^b`, so

```text
str1 + str2 = t^(a+b) = str2 + str1
```

The converse is a classical fact about words: **two strings commute (`xy = yx`) exactly when both are
powers of a common word.** So one comparison decides whether any common divisor exists.

**Its length.** When a common divisor exists, the longest one has length `gcd(len1, len2)`: both strings
are powers of a primitive word `w`, the common divisors are the powers `w^k` whose length divides both
lengths, and the largest such length is the gcd. The answer is the **prefix** of that length.

**Direct alternative.** Try every length that divides both lengths, from the largest down; test whether the
prefix of that length, repeated, reproduces both strings. No theorem needed; slightly more work.

**Euclid on strings.** The recursive form mirrors the gcd algorithm: if the longer string starts with the
shorter one, strip that prefix and continue; if not, there is no common divisor.

**Related periodicity facts.** 459 (repeated substring pattern: `s` in `(s + s)[1:−1]`), 28 / KMP failure
function (the smallest period of a string is `n − π[n−1]` when it divides `n`), 1668, 686.

## Approaches

### 1. A common divisor string exists iff s1 + s2 == s2 + s1; then the answer is the prefix of length gcd(len1, len2)

**Complexity.** O(m + n) time and space.

**Choose it when** asked this question.

<!-- code: concatenation_test_and_gcd -->

### 2. Try every common divisor of the two lengths from the largest down and check whether the prefix builds both strings

**Complexity.** O((m + n) · number of common divisors).

**Choose it when** a proof-free solution is preferred.

<!-- code: try_divisor_lengths -->

## The general form

*Periodic strings: periods, powers and their lengths behave like divisibility of numbers.*

- 1071 Greatest Common Divisor of Strings.
- 459 Repeated Substring Pattern.
- 686 Repeated String Match.
- 914 X of a Kind in a Deck of Cards (gcd of counts).
- 1979 Find Greatest Common Divisor of Array.

## Edge cases

- No common divisor (`""`), including strings with different letters.
- Identical strings (the string itself).
- Coprime lengths with a single repeated letter (one letter).
- A shared prefix that does not divide.

## Related problems

- 459 Repeated Substring Pattern, 686, 914.
