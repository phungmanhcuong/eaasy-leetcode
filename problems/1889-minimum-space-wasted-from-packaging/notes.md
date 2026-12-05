## The task

Packages have sizes. You must buy all boxes from **one** supplier (each supplier offers some box sizes, as many of
each as you like). Each package goes in its own box that is at least as big. Minimise the total wasted space
(box size − package size, summed), modulo 10⁹ + 7, or return −1 if no supplier works.

## Background

**For one supplier, each package takes the smallest box that fits.** With sorted packages and sorted box sizes, the
packages between two box sizes all use the larger box. Binary search finds how many packages each box size takes.

**Waste = (total box space) − (total package size).** The second part is the same for every supplier.

**Why it is fast enough.** The work per supplier is proportional to its number of box sizes (times `log n`), and the
total number of box sizes over all suppliers is at most 10⁵.

## Approaches

### 1. Sort the packages; for each supplier with a box big enough for the largest package, go through its sorted boxes and find with binary search how many packages each box size takes; waste = total box space - total package size

**Complexity.** O(n log n + B log n) for `B` box sizes in total.

<!-- code: per_supplier -->

## The general form

*Assign sorted items to sorted bins: binary search the boundaries, compute totals in bulk.*

- 1889 Minimum Space Wasted From Packaging.
- 1818 Minimum Absolute Sum Difference.

## Edge cases

- No supplier has a big enough box (−1).

## Related problems

- 1818.
