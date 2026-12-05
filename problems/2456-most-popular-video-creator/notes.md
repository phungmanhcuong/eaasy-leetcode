## The task

Each video has a creator, an id and a view count. A creator's popularity is the total views of their videos. For every
creator with the highest popularity, return `[creator, id of their most viewed video]` (the smallest id on ties).

## Background

**Two things per creator:** the total views (it can pass 32 bits), and the best video so far by (most views, then smallest
id). Then pick every creator whose total equals the highest.

**Checking.** The creators can be listed in any order.

## Approaches

### 1. For each creator, add up their views and remember their best video (most views, then the smallest id); return every creator with the highest total, with their best video

**Complexity.** O(n log n) at most (from comparing ids).

<!-- code: totals_and_best_video -->

## The general form

*Totals and a "best item" per group, both in one pass.*

- 2456 Most Popular Video Creator.
- 2284 Sender With Largest Word Count.

## Edge cases

- Several creators tied for the top.
- A creator's videos tied for the most views.

## Related problems

- 2284.
