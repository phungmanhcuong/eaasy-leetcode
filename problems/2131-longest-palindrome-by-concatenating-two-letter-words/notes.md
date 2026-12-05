## The task

Each word has two letters. Choose some words and put them in any order to build the longest palindrome. Return its
length.

## Background

**Words go on opposite ends in pairs.** A word like `lc` needs its reverse `cl` on the other side. Each such pair adds
4 letters.

**Words with two equal letters** (like `gg`) are their own reverse, so they pair with each other.

**The middle.** One leftover word with two equal letters can sit in the very middle, adding 2.

## Approaches

### 1. Count the words; a word and its reverse can go on opposite ends (4 letters per pair); words like 'aa' pair with themselves; one leftover 'aa'-type word can sit in the middle

**Complexity.** O(n).

<!-- code: count_pairs -->

## The general form

See [problem 409](../0409-longest-palindrome/README.md): a palindrome is pairs on both sides plus at most one middle
piece.

- 2131 Longest Palindrome by Concatenating Two Letter Words.
- 409 Longest Palindrome.

## Edge cases

- An odd number of the same double-letter word.

## Related problems

- 409.
