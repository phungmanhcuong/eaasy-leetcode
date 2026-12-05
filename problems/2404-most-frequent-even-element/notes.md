## The task

Return the even number that appears most often (the smallest one on ties), or −1 if there is no even number.

## Background

**Count only the even numbers,** then pick by (highest count, smallest value).

## Approaches

### 1. Count the even numbers; return the most common one, the smallest on ties, or -1 if there are none

**Complexity.** O(n).

<!-- code: count_evens -->

## The general form

*Most common item with a tie-break: count, then compare by a pair of keys.*

- 2404 Most Frequent Even Element.
- 1636 Sort Array by Increasing Frequency.

## Edge cases

- No even numbers (−1).
- 0 is even.

## Related problems

- 1636.
