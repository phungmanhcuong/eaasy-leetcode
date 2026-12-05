## The task

Same as [problem 3503](../3503-longest-palindrome-after-substring-concatenation-i/README.md), with strings up to 1000 letters.

## Background

The method of 3503 is already O(n · m) for the matching table and O(n²) for the palindromes, which is about a million steps here. See 3503 for why
every answer has the shape `A + P + B`.

## Approaches

### 1. Same as part I: A + P + B with B = A reversed and the middle palindrome next to A in s or next to B in t; the O(n * m) match table is fast enough for 1000 letters

**Complexity.** O(n · m + n² + m²).

<!-- code: match_and_middle -->

## The general form

*Palindromes across two strings: match one string backwards against the other, and let a one-string palindrome fill the middle.*

- 3504 Longest Palindrome After Substring Concatenation II.
- 3503 Longest Palindrome After Substring Concatenation I.

## Edge cases

- The middle comes from `t`.

## Related problems

- 3503.
