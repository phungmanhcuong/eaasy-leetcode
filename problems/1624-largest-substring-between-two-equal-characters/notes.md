## The task

Return the length of the longest substring that lies **between two equal letters** (not counting those two),
or −1 if no letter appears twice.

## Background

**For each letter, the farthest pair is its first and last copy.** Remember where each letter first appeared;
at every later copy, the gap is `i − first − 1`. Keep the largest gap.

## Approaches

### 1. Remember where each letter first appeared; at every later copy, the letters strictly between them count i - first - 1

**Complexity.** O(n) time, O(26) space.

<!-- code: first_seen -->

## The general form

*Farthest equal pair: remember the first position of each value.*

- 1624 Largest Substring Between Two Equal Characters.
- 1371 Find the Longest Substring Containing Vowels in Even Counts.

## Edge cases

- No repeated letter (−1).
- Two equal letters next to each other (0).

## Related problems

- 1371.
