## The task

`s` is made of anagrams of some string `t`, one after another. Return the shortest possible length of `t`.

## Background

**The length must divide `n`.** Try each divisor from small to large. For a length `L`, cut `s` into blocks of `L` letters; it works if
every block has the same letter counts as the first one.

## Approaches

### 1. The base string's length must divide n; try each divisor from small to large and check that every block of that length has the same letter counts as the first block

**Complexity.** O(n · d(n)), where d(n) is the number of divisors.

<!-- code: try_divisors -->

## The general form

*"Is it made of repeated blocks?": try the divisors of the length.*

- 3138 Minimum Length of Anagram Concatenation.
- 459 Repeated Substring Pattern.

## Edge cases

- All letters the same (1).

## Related problems

- 459.
