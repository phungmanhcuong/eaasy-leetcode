## The task

Repeatedly take the smallest unmarked number (the leftmost on ties), add it to the score, and mark it and its two
neighbours. Stop when everything is marked. Return the score.

## Background

**Follow the rule with a sorted order.** Sorting the indexes by (value, index) gives the order in which numbers are
considered. Skip any that are already marked.

## Approaches

### 1. Go through the indexes in order of (value, index); if an index is not marked yet, add its value and mark it and both neighbours

**Complexity.** O(n log n).

<!-- code: smallest_first_marking -->

## The general form

*"Repeatedly take the smallest that is still allowed": sort once, skip what was blocked.*

- 2593 Find Score of an Array After Marking All Elements.
- 2558 Take Gifts From the Richest Pile.

## Edge cases

- Ties (the leftmost first).

## Related problems

- 2558.
