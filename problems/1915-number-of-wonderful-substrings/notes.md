## The task

The word uses only the letters `a` to `j`. A substring is *wonderful* if at most one letter appears an odd number
of times. Count the wonderful substrings.

## Background

**This is [problem 1542](../1542-find-longest-awesome-substring/README.md) with counting instead of length.** Keep a
10-bit mask of letter parities over the prefix. A substring between two prefixes is wonderful when the two masks
are **equal** (all even) or differ in **exactly one bit** (one odd letter).

So for each position, add the number of earlier prefixes with the same mask, plus those with each of the 10
one-bit-different masks.

## Approaches

### 1. A 10-bit mask of letter parities; a substring is wonderful when its two end masks are equal or differ in one bit; count earlier masks of each kind

**Complexity.** O(10 · n) time, O(1024) space.

<!-- code: parity_mask_counts -->

## The general form

See [problem 1542](../1542-find-longest-awesome-substring/README.md): parity masks over prefixes.

- 1915 Number of Wonderful Substrings.
- 1542 Find Longest Awesome Substring.
- 1371 Find the Longest Substring Containing Vowels in Even Counts.

## Edge cases

- All letters different.
- Large counts (64 bits).

## Related problems

- 1542, 1371.
