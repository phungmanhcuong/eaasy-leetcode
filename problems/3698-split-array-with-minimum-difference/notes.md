## The task

Cut the array into a non-empty left part that is strictly increasing and a non-empty right part that is strictly decreasing. Return the smallest
possible difference between their sums, or −1 if no cut works.

## Background

**Which cuts are allowed?** Mark every prefix that is strictly increasing and every suffix that is strictly decreasing. A cut works when both sides are
marked. Running sums give each difference.

## Approaches

### 1. Mark which prefixes are strictly increasing and which suffixes are strictly decreasing; try every cut where both sides qualify and keep the smallest difference of sums

**Complexity.** O(n).

<!-- code: valid_cuts -->

## The general form

*Cuts with a rule on each side: precompute "prefix ok" and "suffix ok", then scan the cuts.*

- 3698 Split Array With Minimum Difference.
- 2270 Number of Ways to Split Array.

## Edge cases

- No valid cut (−1).

## Related problems

- 2270.
