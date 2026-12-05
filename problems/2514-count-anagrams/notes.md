## The task

A string has words separated by single spaces. An *anagram* rearranges the letters inside each word (words keep their
places). Count the different anagrams, modulo 10⁹ + 7.

## Background

**Words are independent,** so multiply the counts for each word.

**One word.** A word of length `L` can be ordered in `L!` ways, but swapping equal letters gives the same word. So divide by
`c!` for each letter that appears `c` times: `L! / (c₁! · c₂! · …)`.

**Dividing modulo a prime** means multiplying by the inverse, `x^(p−2)` (Fermat's little theorem).

## Approaches

### 1. Each word is rearranged on its own; a word of length L with letter counts c1, c2, ... has L! / (c1! c2! ...) arrangements; multiply over the words, using factorials and modular inverses

**Complexity.** O(n + log mod) per letter group.

<!-- code: multinomials -->

## The general form

*Arrangements with repeats: n! divided by the factorial of each repeat count.*

- 2514 Count Anagrams.
- 1641 Count Sorted Vowel Strings.

## Edge cases

- Words with one letter repeated.

## Related problems

- 1641.
