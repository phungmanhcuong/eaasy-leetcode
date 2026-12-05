## The task

Places with names and scores are added over time. A place ranks higher with a higher score; for equal scores, the name
that comes first in the alphabet ranks higher. The `i`-th call to `get()` returns the `i`-th best place among those added
so far.

## Background

**The asked-for rank only goes up by one per `get`.** Keep two heaps:

- `top`: the best `i − 1` places so far, with the **worst** of them on top;
- `rest`: everything else, with the **best** on top.

**add:** push the new place into `top`, then move `top`'s worst place to `rest`. This keeps `top` at the same size and
makes sure it still holds the very best places.

**get:** the best place in `rest` is exactly the `i`-th best overall. Move it to `top` (its size grows by one, matching
the next `get`) and return it.

## Approaches

### 1. Keep the best i places in one heap (worst of them on top) and everything else in another (best on top); add pushes into the first and moves its worst to the second; get moves the best of the second into the first and returns it

**Complexity.** O(log n) per call.

<!-- code: two_heaps -->

## The general form

See [problem 295](../0295-find-median-from-data-stream/README.md): two heaps split the items at a rank you need to read.

- 2102 Sequentially Ordinal Rank Tracker.
- 295 Find Median from Data Stream.

## Edge cases

- Equal scores (the name decides).

## Related problems

- 295.
