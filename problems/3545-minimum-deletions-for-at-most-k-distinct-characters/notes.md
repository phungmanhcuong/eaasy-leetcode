## The task

Delete as few letters as possible so that at most `k` different letters remain.

## Background

**Remove whole letters, the rarest first.** To get rid of a letter, all its copies must go. Removing the letters with the fewest copies costs the
least.

## Approaches

### 1. Count each letter; if more than k letters appear, delete all copies of the rarest ones until only k remain

**Complexity.** O(n).

<!-- code: drop_rarest -->

## The general form

*"Keep at most k kinds": drop the kinds with the smallest counts.*

- 3545 Minimum Deletions for At Most K Distinct Characters.
- 1481 Least Number of Unique Integers after K Removals.

## Edge cases

- Already `k` or fewer letters (0).

## Related problems

- 1481.
