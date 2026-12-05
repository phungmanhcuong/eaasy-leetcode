## The task

The *beauty* of a string is (count of its most common letter) − (count of its least common letter, among letters
that appear). Return the total beauty of all substrings.

## Background

**Grow substrings from each start.** For a fixed start, extending the substring by one letter only changes one
count. So keep the 26 counts and add the beauty after each extension. With at most 500 letters this is about
125,000 substrings × 26 letters.

## Approaches

### 1. For each start, extend the substring one letter at a time keeping letter counts; add (most common count - least common count) each time

**Complexity.** O(n² · 26).

<!-- code: grow_each_start -->

## The general form

*A statistic over all substrings: fix the start, grow the end, update the counts.*

- 1781 Sum of Beauty of All Substrings.
- 1638 Count Substrings That Differ by One Character.

## Edge cases

- A single letter (0).

## Related problems

- 1638.
