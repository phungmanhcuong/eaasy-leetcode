## The task

Each day has a list of survey responses. Remove repeats within each day, then return the response that appears most often overall. On a tie,
return the one that comes first in dictionary order.

## Background

**Count each response once per day,** using a set for each day. Then pick the best by (count, then name).

## Approaches

### 1. Remove repeats inside each day, count how many days each response appears in, and return the most common one (the smallest in dictionary order on a tie)

**Complexity.** O(total length).

<!-- code: count_once_per_day -->

## The general form

*"Most common, ties by name": count, then sort by (−count, name).*

- 3527 Find the Most Common Response.
- 692 Top K Frequent Words.

## Edge cases

- A tie in counts.

## Related problems

- 692.
