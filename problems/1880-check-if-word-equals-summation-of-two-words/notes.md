## The task

Each letter stands for a digit (`a = 0` … `j = 9`), so a word is a number. Is `first + second = target`?

## Background

**Convert and add.** Words have at most 8 letters, so the values fit in an int.

## Approaches

### 1. Turn each word into a number (a = 0, b = 1, ...) and check first + second == target

**Complexity.** O(total length).

<!-- code: word_value -->

## The general form

*Letters standing for digits: build the number digit by digit.*

- 1880 Check if Word Equals Summation of Two Words.
- 1837 Sum of Digits in Base K.

## Edge cases

- Leading `a`s (leading zeros).

## Related problems

- 1837.
