## The task

Same as [problem 3305](../3305-count-of-substrings-containing-every-vowel-and-k-consonants-i/README.md), with up to 2 · 10⁵ letters.

## Background

**"Exactly" is hard, "at least" is easy.** A window with all vowels and at least `c` consonants stays good when it grows to the left. So a
sliding window can count those substrings: for each end, shrink while still good; then every start before the left edge works.

**Subtract.** Exactly `k` consonants = (at least `k`) − (at least `k + 1`).

## Approaches

### 1. 'Exactly k consonants' = 'at least k' minus 'at least k + 1'; count 'all vowels and at least c consonants' with a sliding window that adds, for each end, the number of starts before the left edge

**Complexity.** O(n).

<!-- code: at_least_twice -->

## The general form

*Count windows with "exactly k": count "at least k" minus "at least k + 1".*

- 3306 Count of Substrings Containing Every Vowel and K Consonants II.
- 992 Subarrays with K Different Integers.

## Edge cases

- `k = 0`.

## Related problems

- 3305, 992.
