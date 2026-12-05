## The task

You may swap any two letters, inside a word or between words, as often as you like. Return the most words that can be palindromes at the
same time.

## Background

**Letters move freely,** so only the letter counts over all words matter.

**What a palindrome needs.** A word of length `L` needs `L / 2` pairs of equal letters (rounded down). If `L` is odd, the middle letter can
be anything. So count how many pairs of equal letters exist in total.

**Fill short words first.** They need the fewest pairs, so they give the most palindromes.

## Approaches

### 1. Letters can move freely between words, so only the number of letter pairs matters; a word of length L needs L / 2 pairs; fill the shortest words first

**Complexity.** O(total letters + n log n).

<!-- code: shortest_first -->

## The general form

*Rearranging freely: count the resources (here, letter pairs), then serve the cheapest requests first.*

- 3035 Maximum Palindromes After Operations.
- 409 Longest Palindrome.

## Edge cases

- Words of length 1 (always palindromes).

## Related problems

- 409.
