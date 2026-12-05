## The task

Customers live at points on a 100 × 100 map. Place a service centre anywhere (not only at whole-number
points) so that the **sum of straight-line distances** to all customers is as small as possible. Return that
sum (an error up to 10⁻⁵ is accepted).

## Background

**There is no simple formula** for this point (the *geometric median*). But the total distance has a very
useful shape: it is **convex**, like a bowl. It has one lowest point and no other dips.

**Ternary search finds the bottom of a bowl.** On an interval, compare the function at the two points that
split it into thirds; the bottom cannot be in the third next to the higher value, so throw that third away.
After 100 rounds the interval is tiny.

**Two dimensions: search inside a search.** For a fixed `x`, the best `y` is found by a ternary search over
`y`. The result, "best total for this `x`", is again convex in `x`, so a ternary search over `x` finds the
answer.

**Other ways:** gradient descent, or Weiszfeld's method (move the point to a weighted average of the
customers). A simple "step in 4 directions, halve the step" search also usually works, but it can get stuck
at a customer's location in rare cases.

**Related:** 296 (best meeting point: with grid distances, where the median of x and y is exact), 462.

## Approaches

### 1. The total distance is a convex function of the centre; ternary-search x, and for each x ternary-search the best y

**Complexity.** O(n · 100 · 100 · 2 · 2) ≈ 2 · 10⁶ distance computations for 50 customers.

<!-- code: nested_ternary -->

## The general form

*Minimise a convex function: ternary search (nested for several dimensions).*

- 1515 Best Position for a Service Centre.
- 296 Best Meeting Point.
- 462 Minimum Moves to Equal Array Elements II.

## Edge cases

- One customer (0).
- Customers on a line (the answer is the 1-D median distance).

## Related problems

- 296, 462.
