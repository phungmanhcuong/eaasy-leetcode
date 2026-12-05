## The task

You have up to 12 sorted lists. Merging two lists costs (length of the first) + (length of the second) + |difference of their medians|, and leaves one
merged list. Keep merging until one list is left. Return the least total cost.

## Background

**A group's result does not depend on the order.** However a group of lists was merged, the final list holds the same numbers, so its length and
median are fixed.

**Subset DP.** `best[S]` is the cheapest way to merge the lists in set `S` into one. The last merge joins two groups `A` and `B` that split `S`:
`best[S] = min best[A] + best[B] + len(A) + len(B) + |med(A) − med(B)|`. Going through all splits of all sets takes about `3^k` steps.

## Approaches

### 1. Whatever the order, a merged group of lists always has the same length and median; so best[S] = cheapest way to merge the lists in set S into one = the best split of S into two groups, each merged first, plus the cost of merging those two

**Complexity.** O(3^k + 2^k · total length).

<!-- code: merge_by_subsets -->

## The general form

*Merging a few items in the best order, when a group's result does not depend on how it was built: DP over subsets with "last split".*

- 3801 Minimum Cost to Merge Sorted Lists.
- 1000 Minimum Cost to Merge Stones.

## Edge cases

- Two lists (one merge).

## Related problems

- 1000.
