## The task

You eat candies type by type: all of type 0 before any of type 1, and so on. Each day you eat at least one
candy and at most `dailyCap`. For each query `(type, day, cap)`, can you be eating a candy of `type` on day
`day` (counting from 0)?

## Background

**Number the candies in eating order.** Type `t` occupies numbers `before[t] + 1 … before[t + 1]`, where
`before[t]` is the total of all earlier types (a prefix sum).

**By the end of day `day`**, you have eaten somewhere between `day + 1` candies (one per day) and
`(day + 1) · cap` candies (as many as allowed every day). And any number in between is possible.

**You can eat type `t` on that day exactly when these two ranges overlap:**

- you have not already finished type `t` too early: `day + 1 ≤ before[t + 1]`;
- you can reach type `t` in time: `(day + 1) · cap > before[t]`.

**Use 64-bit numbers:** `(day + 1) · cap` can be 10¹⁸.

## Approaches

### 1. By the end of the favourite day you have eaten between day + 1 and (day + 1) * cap candies; the favourite type occupies a range of positions in eating order; answer yes when the two ranges overlap

**Complexity.** O(n + q).

<!-- code: eaten_range_overlap -->

## The general form

*"Can this happen at time t?": find the range of possible states at t and check it overlaps the target.*

- 1744 Can You Eat Your Favorite Candy on Your Favorite Day?
- 1482 Minimum Number of Days to Make m Bouquets.

## Edge cases

- Huge counts and caps (64-bit products).
- Day 0.

## Related problems

- 1482.
