## The task

While at least 3 numbers are left, remove any two of the first three; the cost is the larger of the two. When fewer than 3 are left, remove them
all for the cost of the largest. Return the least total cost.

## Background

**What the array looks like.** Each step removes two of the first three and keeps one. So the array is always "one kept number" followed by
"everything from index `i` on". The state is `(kept index j, i)`, and `i` moves forward by 2 each step.

**Three choices per step.** Keep the first, the second or the third of the front three. Paying the larger of the two removed numbers each time,
a table over all states gives the least cost.

## Approaches

### 1. The front of the array is always one kept number plus everything from some index i on; state (kept index, i); each step removes two of the three front numbers in one of three ways, paying the larger; fewer than three left means removing all

**Complexity.** O(n²).

<!-- code: kept_and_next -->

## The general form

*Remove from the front with a choice of what stays: the state is (what stayed, where the rest starts).*

- 3469 Find Minimum Cost to Remove Array Elements.
- 1690 Stone Game VII.

## Edge cases

- One or two numbers.

## Related problems

- 1690.
