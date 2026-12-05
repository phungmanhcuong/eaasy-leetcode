## The task

Can at most one swap of two letters **in one of the strings** make the strings equal?

## Background

**Find where they differ.** No differences: already equal. Exactly two: swapping must fix both, so the letters
must be crossed (`s1[i] = s2[j]` and `s1[j] = s2[i]`). Any other number of differences: no.

## Approaches

### 1. List the positions where the strings differ; the answer is yes for 0 differences, or for exactly 2 that are each other's letters swapped

**Complexity.** O(n).

<!-- code: two_differences -->

## The general form

*"Fixable with one swap": count the differences; there must be 0 or exactly 2 crossed ones.*

- 1790 Check if One String Swap Can Make Strings Equal.
- 859 Buddy Strings.

## Edge cases

- Already equal.
- Exactly one difference (no).

## Related problems

- 859.
