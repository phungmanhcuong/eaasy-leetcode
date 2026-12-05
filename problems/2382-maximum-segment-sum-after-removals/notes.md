## The task

Numbers are positive. The removals take numbers out one by one, splitting the array into segments of numbers still
present. After each removal, return the largest segment sum.

## Background

**Splitting is hard; joining is easy.** Run time backwards: start with nothing, and add the numbers back in reverse
removal order. Adding a number can only join it with the segments on its left and right, which union-find does well. Keep
each segment's sum at its root.

**The best sum only grows** when adding numbers back (all numbers are positive), so a running maximum is enough. The
answer after removal `q` is the best sum just before number `q` is added back.

## Approaches

### 1. Removing breaks segments apart, which is hard; adding is easy: go through the removals backwards, add each number back, join it with its neighbours' segments (union-find with sums), and track the best segment sum

**Complexity.** O(n · α(n)).

<!-- code: add_back_in_reverse -->

## The general form

*Deletions that split things: process them in reverse as insertions that merge, with union-find.*

- 2382 Maximum Segment Sum After Removals.
- 1970 Last Day Where You Can Still Cross.

## Edge cases

- The last removal leaves nothing (0).

## Related problems

- 1970.
