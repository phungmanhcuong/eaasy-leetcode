## The task

Two words are *similar* if they use exactly the same set of letters. Count the similar pairs.

## Background

**A word's letter set is its key.** Turn each word into its set of letters (a 26-bit mask works), then count pairs with
equal keys as you go.

## Approaches

### 1. Two words are similar when they use the same set of letters; turn each word into a 26-bit mask and count pairs of equal masks

**Complexity.** O(total length).

<!-- code: mask_pairs -->

## The general form

*Count equal pairs: compute a key per item, count keys.*

- 2506 Count Pairs Of Similar Strings.
- 1512 Number of Good Pairs.

## Edge cases

- Repeated letters do not matter.

## Related problems

- 1512.
