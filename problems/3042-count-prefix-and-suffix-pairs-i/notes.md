## The task

Count the pairs `i < j` where `words[i]` is both a prefix and a suffix of `words[j]`.

## Background

**The list is tiny** (at most 50 words), so check every pair. For the big version, see
[problem 3045](../3045-count-prefix-and-suffix-pairs-ii/README.md).

## Approaches

### 1. The list is tiny, so check every pair i < j: is words[i] both a prefix and a suffix of words[j]?

**Complexity.** O(n² · L).

<!-- code: check_pairs -->

## The general form

*Small input: try every pair.*

- 3042 Count Prefix and Suffix Pairs I.
- 3045 Count Prefix and Suffix Pairs II.

## Edge cases

- A word longer than its partner (never a prefix).

## Related problems

- 3045.
