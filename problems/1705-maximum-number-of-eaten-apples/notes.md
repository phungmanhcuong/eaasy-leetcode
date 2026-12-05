## The task

On day `i` a tree grows `apples[i]` apples that rot after `days[i]` days (on day `i + days[i]`). You can eat
at most one apple a day, and you may keep eating after the last growing day. Return the most apples you can
eat.

## Background

**Always eat the apple that rots soonest.** An apple that will rot soon is the most urgent; one that lasts
longer can wait. Swapping the order never helps.

**Keep the batches in a min-heap by rot day.** Each day: add today's batch, throw away batches that have
rotted (or are used up), then eat one apple from the batch on top.

Keep going after the last day while apples are left.

**Related "earliest deadline first" problems:** 1353 (events attended), 630, 1488.

## Approaches

### 1. Keep the apples you have in a min-heap by the day they rot; each day add the new apples, throw away rotten ones, and eat one from the batch that rots soonest

**Complexity.** O((n + days) log n).

<!-- code: heap_by_rot_day -->

## The general form

*Use items before they expire: always take the one with the earliest deadline (a min-heap).*

- 1705 Maximum Number of Eaten Apples.
- 1353 Maximum Number of Events That Can Be Attended.

## Edge cases

- Days with no apples.
- Eating continues after the last day.

## Related problems

- 1353.
