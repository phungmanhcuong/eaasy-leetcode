## The task

A word is *k-special* if any two letter counts differ by at most `k`. Return the fewest letters to delete to make it k-special.

## Background

**Fix the lowest count we keep.** It can be taken as one of the existing counts (lowering it further never helps). Then:

- letters with a smaller count must be deleted completely;
- letters with a count above `low + k` are cut down to `low + k`;
- the rest stay.

Try each count as `low` and keep the cheapest. There are at most 26 counts.

## Approaches

### 1. Try each letter's count as the lowest count we keep; letters below it are deleted completely, letters above it + k are cut down to it + k; keep the cheapest

**Complexity.** O(n + 26²).

<!-- code: try_each_floor -->

## The general form

*"All values within k of each other": fix the lowest value, then fix everything else around it.*

- 3085 Minimum Deletions to Make String K-Special.
- 1647 Minimum Deletions to Make Character Frequencies Unique.

## Edge cases

- Already k-special (0).

## Related problems

- 1647.
