## The task

Rearrange the letters of `s` into the smallest string (dictionary order) that is strictly greater than `target`, or return an empty string. Both have
the same length.

## Background

**Shape of the answer.** It copies `target` for some prefix, then has a letter bigger than `target`'s letter at that spot, then the rest in sorted
order (as small as possible). A longer copied prefix gives a smaller answer, so try the longest prefix that `s`'s letters can copy first, and move
left until a bigger letter is available.

## Approaches

### 1. The answer copies target as long as possible, then puts the smallest available letter bigger than target's letter, then the remaining letters in sorted order; try the longest copied prefix first and move left until one works

**Complexity.** O(26 · n).

<!-- code: longest_shared_prefix -->

## The general form

*"Smallest arrangement greater than a target": share the longest possible prefix, step up once, then sort the rest.*

- 3720 Lexicographically Smallest Permutation Greater Than Target.
- 31 Next Permutation.

## Edge cases

- `target` already the largest arrangement (empty string).

## Related problems

- 31.
