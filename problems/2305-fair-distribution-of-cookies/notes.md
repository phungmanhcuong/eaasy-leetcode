## The task

Give every bag of cookies to one of `k` children (whole bags only). The *unfairness* is the most cookies any one child
gets. Return the smallest possible unfairness.

## Background

**At most 8 bags,** so trying all ways to hand them out is possible: each bag goes to one of `k` children.

**Two cuts make it fast.**

- If giving a bag to a child would already reach the best unfairness found so far, that branch cannot win; skip it.
- If two children currently have the same total, giving the bag to either leads to the same results; try only one.

## Approaches

### 1. Give the bags out one by one to each child (at most 8 bags), keeping the best unfairness found; stop a branch once a child already has more than the best; skip children with the same total so equal branches are not repeated

**Complexity.** O(kⁿ) in the worst case, much less with the cuts.

<!-- code: assign_bags -->

## The general form

See [problem 1723](../1723-find-minimum-time-to-finish-all-jobs/README.md): split few items among workers to minimise
the largest load: backtracking with pruning.

- 2305 Fair Distribution of Cookies.
- 1723 Find Minimum Time to Finish All Jobs.
- 698 Partition to K Equal Sum Subsets.

## Edge cases

- As many children as bags.

## Related problems

- 1723, 698.
