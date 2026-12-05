## The task

Delete as few letters as possible so that no two different letters appear the same number of times. (A letter
that is deleted completely no longer counts.)

## Background

**Only the counts matter.** We need all non-zero counts to be different.

**Greedy from the largest count down.** Keep the largest count as it is. Each next count must be below the
previous kept count; if it is not, lower it to one less than that (or to 0, removing the letter). Lowering
as little as possible keeps the most room for the counts below it.

## Approaches

### 1. Go through the letter counts from largest to smallest; lower each count until it is below the previous one (or 0), counting the deletions

**Complexity.** O(n + 26 log 26).

<!-- code: lower_until_free -->

## The general form

*Make values distinct with the fewest decrements: sort, and push each value just below the previous one.*

- 1647 Minimum Deletions to Make Character Frequencies Unique.
- 945 Minimum Increment to Make Array Unique (the same idea going up).

## Edge cases

- Many letters with the same count.
- A single letter.

## Related problems

- 945.
