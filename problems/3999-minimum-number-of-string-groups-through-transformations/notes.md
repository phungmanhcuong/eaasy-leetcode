## The task

A transformation rotates the letters at even positions and, separately, the letters at odd positions. Two words are equivalent if one transformation
turns one into the other. Split the words into the fewest groups of equivalent words.

## Background

**An exact test.** Two words are equivalent exactly when their even-position letters are rotations of each other and their odd-position letters are
too (which also forces the same length). Rotating twice is still a rotation, so equivalence is transitive, and the groups are just the equivalence
classes.

**A standard form.** Replace each part by its smallest rotation. Then two words are equivalent exactly when their pairs of standard forms are equal;
count the different pairs.

**Smallest rotation in linear time.** Compare two candidate start points `i` and `j` on the doubled string. When they first differ after `k` equal
letters, the larger side cannot start the smallest rotation at any of those `k + 1` positions, so jump it past them.

## Approaches

### 1. Two words are in one group exactly when they have the same length and their even-index letters and odd-index letters are rotations of each other; turn each part into its smallest rotation (a linear two-pointer method) and count the different (length, even part, odd part) keys

**Complexity.** O(total length).

<!-- code: smallest_rotations -->

## The general form

*Group items that are equal up to a transformation: map each to a standard form (here the smallest rotation), then count forms.*

- 3999 Minimum Number of String Groups Through Transformations.
- 1163 Last Substring in Lexicographical Order.

## Edge cases

- One-letter words (the odd part is empty).

## Related problems

- 49, 1163.
