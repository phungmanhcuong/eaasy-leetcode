## The task

Each query `[l, r]` may lower any chosen indexes in its range by 1. Can all queries together make every number 0?

## Background

**Each index on its own.** Index `i` can be lowered once per query that covers it. So it works if every number is at most its coverage count. A
difference array counts coverage for all indexes in O(n + q).

## Approaches

### 1. Each query can lower every index in its range by 1, so index i can go down by at most the number of queries covering it; count coverage with a difference array and compare with nums[i]

**Complexity.** O(n + q).

<!-- code: coverage -->

## The general form

*"How many ranges cover each point?": a difference array.*

- 3355 Zero Array Transformation I.
- 3356 Zero Array Transformation II.

## Edge cases

- Numbers already 0.

## Related problems

- 3356.
