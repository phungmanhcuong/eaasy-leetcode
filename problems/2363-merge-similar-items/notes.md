## The task

Two lists of items `[value, weight]` (values distinct within each list). Return `[value, total weight]` for every value,
sorted by value.

## Background

**Add up weights per value,** then sort by value.

## Approaches

### 1. Add up the weights per value from both lists in a sorted map; return the entries in increasing value order

**Complexity.** O((n + m) log(n + m)).

<!-- code: sum_by_value -->

## The general form

*Merge records by key: a map of totals, then sort the keys.*

- 2363 Merge Similar Items.
- 1636 Sort Array by Increasing Frequency.

## Edge cases

- A value in only one list.

## Related problems

- 1636.
