## The task

Each item has a price and a beauty. For each query price, return the highest beauty among items costing at most that
price (0 if none).

## Background

**Sort by price.** The items you can afford form a prefix of the sorted list. Precompute the best beauty in every
prefix (a running maximum). Binary search finds the prefix for each query.

## Approaches

### 1. Sort items by price and keep the best beauty seen so far; for each query, binary search the last item with price at most the query

**Complexity.** O((n + q) log n).

<!-- code: prefix_best -->

## The general form

*"Best value with cost at most x": sort by cost, running max, binary search.*

- 2070 Most Beautiful Item for Each Query.
- 1847 Closest Room.

## Edge cases

- Nothing affordable (0).

## Related problems

- 1847.
