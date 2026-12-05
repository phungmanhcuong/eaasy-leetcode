## The task

Give each tower a positive height up to its limit, with all heights different. Return the largest total, or −1.

## Background

**Tallest limits first.** Sort the limits from high to low. Give each tower the highest height it can have: at most its limit, and one below the
previous tower's height (so all heights stay different). If that reaches 0, it is impossible.

## Approaches

### 1. Sort the limits from high to low; give each tower the highest height that is within its limit and below the previous tower; if a height would drop to 0, it is impossible

**Complexity.** O(n log n).

<!-- code: tallest_first -->

## The general form

*Distinct values under caps: sort the caps and hand out values greedily from the top.*

- 3301 Maximize the Total Height of Unique Towers.
- 945 Minimum Increment to Make Array Unique.

## Edge cases

- Too many towers with small limits (−1).

## Related problems

- 945.
