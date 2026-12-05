## The task

A *super-palindrome* is a palindrome that is also the **square of a palindrome**. Count the super-palindromes
in `[left, right]` (given as strings; values up to 10¹⁸).

## Background

**Search the roots, not the range.** The range has up to 10¹⁸ numbers; the roots are at most 10⁹; and only
**palindromic** roots matter, of which there are about 10⁵ below 10⁹ (a palindrome is determined by its left
half). So:

```text
for every palindrome r ≤ 10^9:   if r² is within [left, right] and r² is a palindrome → count it
```

**Generating all palindromes up to 9 digits.** Take every "half" `h` from 1 to 99 999 and form two
palindromes:

```text
odd length:   h followed by reversed(h) without its first character     123 → 12321
even length:  h followed by reversed(h)                                 123 → 123321
```

Every palindrome with up to 10 digits arises exactly once; roots above 10⁹ are skipped (their squares exceed
the limit). About 2 · 10⁵ candidates, each squared and tested.

**Number range.** Squares reach 10¹⁸, which fits in a signed 64-bit integer (limit ≈ 9.22 · 10¹⁸); the bounds
arrive as strings and are parsed to 64-bit integers. Python integers are unbounded.

**The technique** is the one from 866 (prime palindromes): *when the objects sought are sparse and have a
generative description, enumerate them by construction and test the remaining conditions.* Two reductions are
stacked here: range → square roots (√), then roots → palindromes (another √ in count).

**A curiosity.** There are only 70 super-palindromes below 10¹⁸, and their roots consist almost entirely of the
digits 0, 1, 2 (larger digits cause carries when squaring, which destroy the symmetry): a precomputed list is
a legitimate constant-time answer.

## Approaches

### 1. Generate every palindrome up to the square root of the range and test whether its square is a palindrome

**Complexity.** About 2 · 10⁵ candidate roots, O(digits) work each.

<!-- code: palindromic_roots -->

## The general form

See [problem 866](../0866-prime-palindrome/README.md): search a sparse set by generating its members.

- 906 Super Palindromes (palindromic roots).
- 866 Prime Palindrome.
- 479 Largest Palindrome Product, 564 Find the Closest Palindrome.
- 2081 Sum of k-Mirror Numbers (palindromes in two bases).
- 2217 Find Palindrome With Fixed Length (the k-th palindrome directly from its half).

## Edge cases

- Bounds that are themselves super-palindromes (inclusive on both ends).
- A range containing none.
- The full range up to 10¹⁸.
- Single-digit squares (1, 4, 9).

## Related problems

- 866 Prime Palindrome, 564 Find the Closest Palindrome, 9 Palindrome Number.
