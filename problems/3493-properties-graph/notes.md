## The task

Each row of `properties` is a node. Two nodes are linked if their rows share at least `k` different values. Count the connected groups.

## Background

**Compare rows as sets.** Duplicates inside a row do not count twice, so turn each row into a set. With at most 100 rows of 100 values, comparing
every pair is fast. A union-find joins linked rows and counts the groups.

## Approaches

### 1. Turn each row into a set of values; join two rows in a union-find when they share at least k different values; count the groups

**Complexity.** O(n² · m).

<!-- code: shared_values -->

## The general form

*Build a graph from a pairwise rule, then count components: union-find.*

- 3493 Properties Graph.
- 547 Number of Provinces.

## Edge cases

- Repeated values inside one row.

## Related problems

- 547.
