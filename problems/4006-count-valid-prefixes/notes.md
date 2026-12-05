## The task

A prefix is *valid* if its letters can be rearranged so no two neighbours are equal. Count the valid prefixes of a binary string.

## Background

**Alternating needs balanced counts.** A binary string alternates as `0101…` or `1010…`, so the numbers of 0s and 1s differ by at most 1. Any counts
that close can be arranged that way. Keep the difference as you go and check each prefix.

## Approaches

### 1. Letters can be arranged to alternate exactly when the counts of 0s and 1s differ by at most 1; check every prefix with running counts

**Complexity.** O(n).

<!-- code: count_balance -->

## The general form

*"Can it be rearranged into X?": reduce X to a rule on letter counts.*

- 4006 Count Valid Prefixes.
- 767 Reorganize String.

## Edge cases

- One letter (always valid).

## Related problems

- 767.
