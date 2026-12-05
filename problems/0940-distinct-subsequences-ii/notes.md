## The task

Count the **distinct non-empty subsequences** of a string, modulo 10⁹ + 7.

## Background

A string of length `n` has `2ⁿ` subsequences by position, but equal letters make many of them coincide.

**View 1: group by the last letter.** Let `ends[c]` be the number of distinct subsequences (of the prefix read
so far) that end with letter `c`. Reading a new character `c`:

```text
ends[c] = 1 + Σ ends[all letters]
```

Every distinct earlier subsequence, extended by `c`, gives a distinct subsequence ending in `c`; plus the
single letter `c`. Why **replace** rather than add: every subsequence that ended in `c` before is of the form
`t + c` for an earlier `t` and is therefore produced again; nothing is lost, and nothing is counted twice.
The answer is `Σ ends`.

**View 2: double and subtract.** Let `total` count the distinct subsequences **including the empty one**.
Appending `c` to each of them doubles the count, but the subsequences created by appending `c` at its
**previous** occurrence are created again. There were exactly `before[c]` of those (the value of `total` just
before that occurrence):

```text
total_new = 2 · total − before[c];     before[c] = total (old)
answer = total − 1
```

Both views are the same recurrence written differently.

**Modulus.** Subtraction can go negative in fixed-width arithmetic: add the modulus before reducing.

**Where "subtract the contribution of the previous occurrence" appears again:** 115 (distinct subsequences
equal to a target), 1987 (unique good subsequences of a binary string), 828 / 2262 (per-character
contributions by previous occurrence), 730 (distinct palindromic subsequences).

## Approaches

### 1. Keep, per letter, the number of distinct subsequences ending with it; a new letter c sets its count to (total of all letters + 1)

**Complexity.** O(26 · n) time, O(1) space.

**Choose it when** the argument "replace, do not add" should be explicit.

<!-- code: ends_with_letter -->

### 2. Doubling DP: every character doubles the count, minus what its previous occurrence already produced

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: double_and_subtract -->

## The general form

*Counting distinct subsequences: avoid duplicates by a canonical "last occurrence" rule.*

- 940 Distinct Subsequences II (all of them).
- 1987 Number of Unique Good Subsequences (binary, no leading zeros).
- 115 Distinct Subsequences (occurrences of a pattern: positions count).
- 730 Count Different Palindromic Subsequences.
- 2262 Total Appeal of a String (previous occurrence in substrings).

## Edge cases

- All letters equal (`n` subsequences).
- All letters distinct (`2ⁿ − 1`).
- Long strings (modulus; negative intermediate values).

## Related problems

- 115 Distinct Subsequences, 1987, 730, 828.
