## The task

Some keyboard letters are broken. Count the words of `text` that can still be typed.

## Background

**A word can be typed when it uses no broken letter.** Put the broken letters in a set and check each word.

## Approaches

### 1. Put the broken letters in a set; count words with none of them

**Complexity.** O(length of text).

<!-- code: broken_set -->

## The general form

*"Uses none of these": a set of forbidden items.*

- 1935 Maximum Number of Words You Can Type.
- 1684 Count the Number of Consistent Strings.

## Edge cases

- No broken letters (every word).

## Related problems

- 1684.
