## The task

`pattern` has two letters. Add exactly one of them anywhere in `text`. Maximise the number of times `pattern` appears as
a subsequence (pairs of positions, first letter before second).

## Background

**Counting pairs in one pass.** Walk the text, counting the first letters seen so far. Each second letter forms a pair
with all of them.

**Where to add a letter.** Adding the first letter at the very front pairs it with **every** second letter. Adding the
second letter at the very end pairs it with **every** first letter. Any other place gives fewer, so take the bigger of the
two counts.

**When both letters are the same,** checking "second letter" before counting the letter as a "first letter" keeps a
letter from pairing with itself.

## Approaches

### 1. Count the pattern pairs already in the text in one pass; adding pattern[0] at the very front adds one pair per pattern[1], adding pattern[1] at the very end adds one pair per pattern[0]; take the better

**Complexity.** O(n).

<!-- code: count_and_add_best -->

## The general form

*Count two-letter subsequences: count the first letters seen so far.*

- 2207 Maximize Number of Subsequences in a String.
- 1930 Unique Length-3 Palindromic Subsequences.

## Edge cases

- Both letters of the pattern are the same.

## Related problems

- 1930.
