## The task

Choose at least 3 of the numbers as side lengths of a polygon. The longest side must be shorter than the sum of the others. Return
the largest possible perimeter, or −1.

## Background

**Use the smallest sides with each longest side.** Sort the numbers. If `a[i]` is the longest side, using every smaller number too
gives the biggest perimeter and the best chance to pass the rule. So check each `i`: is `a[i]` less than the sum of `a[0..i−1]`?

## Approaches

### 1. Sort; sides a[0..i] make a polygon when the longest side a[i] is shorter than the sum of the others; check every i with a running sum and keep the biggest perimeter

**Complexity.** O(n log n).

<!-- code: longest_side_check -->

## The general form

*Polygon rule "longest < sum of the rest": sort and compare each side with a running sum.*

- 2971 Find Polygon With the Largest Perimeter.
- 976 Largest Perimeter Triangle.

## Edge cases

- No valid polygon (−1).

## Related problems

- 976.
