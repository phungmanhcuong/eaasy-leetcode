## The task

Each letter's mirror is the letter at the same distance from the other end (`a`↔`z`, `b`↔`y`, …); each digit's mirror is `9 − d`. For every mirror pair
that appears in the string, add |count of one − count of the other|, counting each pair once. Return the total.

## Background

**Only 18 pairs.** There are 13 letter pairs and 5 digit pairs. A pair that does not appear at all adds 0, so just add the difference for every pair.

## Approaches

### 1. Count every character, then add |count(c) - count(mirror c)| once for each of the 13 letter pairs and 5 digit pairs (pairs with neither character add 0)

**Complexity.** O(n).

<!-- code: pair_counts -->

## The general form

*Pairs of related characters: count once, then visit each pair once.*

- 3889 Mirror Frequency Distance.
- 1347 Minimum Number of Steps to Make Two Strings Anagram.

## Edge cases

- A character whose mirror is missing (its full count).

## Related problems

- 1347.
