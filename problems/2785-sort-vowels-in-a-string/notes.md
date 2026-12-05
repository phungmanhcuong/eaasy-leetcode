## The task

Keep the consonants where they are, and sort the vowels (by character code, so uppercase comes before lowercase) among the
vowel positions.

## Background

**Pull out, sort, put back.** Collect the vowels, sort them, then walk the string again and fill each vowel position with the
next sorted vowel.

## Approaches

### 1. Take the vowels out, sort them by character code, and put them back into the vowel positions in order

**Complexity.** O(n log n).

<!-- code: sorted_vowels -->

## The general form

*Sort only some positions: extract, sort, refill in order.*

- 2785 Sort Vowels in a String.
- 345 Reverse Vowels of a String.

## Edge cases

- No vowels.

## Related problems

- 345.
