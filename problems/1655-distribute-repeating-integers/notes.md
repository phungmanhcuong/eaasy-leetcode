## The task

You have numbers (at most 50 different values). Customer `i` wants `quantity[i]` copies of **one** value
(the same value for all their items). Can every customer be served, with each number used at most once?

## Background

**Only the counts matter.** Replace the numbers by how many copies of each value there are.

**There are at most 10 customers**, so a bitmask of "who is served" has at most 1,024 values. Go through the
value counts one at a time. A value with `count` copies can serve any **group** of customers whose total
wish fits into `count`.

```text
can[mask] after this value = can[mask] before, or
                             can[mask without sub] before, for some sub ⊆ mask with need[sub] ≤ count
```

**Going through all subsets of a mask** uses `sub = (sub − 1) & mask`. Over all masks this is 3ᵐ steps
(about 59,000 for `m = 10`), per value.

**Precompute `need[mask]`**, the total wish of a group, so each check is O(1).

**Related bitmask DPs:** 698 (partition into k equal subsets), 1723, 1986.

## Approaches

### 1. Only the counts of each number matter; go through the counts one by one, keeping which customers are already served (bitmask); a count can serve any group of customers whose total need fits

**Complexity.** O(k · 3ᵐ) time for `k` different values, O(2ᵐ) space.

<!-- code: mask_over_customers -->

## The general form

*Assign small groups to bins: bitmask over the small side, enumerate subsets for each bin.*

- 1655 Distribute Repeating Integers.
- 698 Partition to K Equal Sum Subsets.
- 1723 Find Minimum Time to Finish All Jobs.

## Edge cases

- One value serving several customers.
- Enough items in total, but split across too many values.

## Related problems

- 698, 1723.
