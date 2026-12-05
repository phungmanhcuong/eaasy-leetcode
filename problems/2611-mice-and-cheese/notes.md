## The task

Two mice eat all the cheese. The first mouse eats exactly `k` pieces; the second eats the rest. Piece `i` is worth
`reward1[i]` to the first mouse and `reward2[i]` to the second. Return the most total points.

## Background

**Start with the second mouse eating everything.** Then giving piece `i` to the first mouse changes the total by
`reward1[i] − reward2[i]`. Exactly `k` pieces must switch, so pick the `k` biggest changes (even negative ones, if needed).

## Approaches

### 1. Start by giving every cheese to the second mouse; switching cheese i to the first mouse gains reward1[i] - reward2[i]; make the k switches with the biggest gains

**Complexity.** O(n log n).

<!-- code: best_switches -->

## The general form

*Split items between two options with a fixed count for one: start all on one side, switch the best k.*

- 2611 Mice and Cheese.
- 1029 Two City Scheduling.

## Edge cases

- `k = 0` or `k = n`.

## Related problems

- 1029.
