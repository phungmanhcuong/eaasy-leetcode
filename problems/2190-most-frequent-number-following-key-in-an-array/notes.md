## The task

Among the numbers that come right after `key`, return the one that appears there most often (it is unique).

## Background

**Count what follows each key.**

## Approaches

### 1. For every place where key appears, count the number right after it; return the most counted

**Complexity.** O(n).

<!-- code: count_followers -->

## The general form

*Count neighbouring pairs, then take the most common.*

- 2190 Most Frequent Number Following Key In an Array.
- 169 Majority Element.

## Edge cases

- The key is followed by itself.

## Related problems

- 169.
