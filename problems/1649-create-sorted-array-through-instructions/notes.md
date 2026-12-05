## The task

Insert numbers one by one into a sorted list. Inserting a number costs the smaller of: how many numbers
already in the list are **strictly smaller**, and how many are **strictly larger**. Return the total cost,
modulo 10⁹ + 7.

## Background

**We only need two counts per insertion.** "How many inserted values are below `x`" and "how many are above
`x`". A **Fenwick tree** (binary indexed tree) over the values answers "how many are at most `x`" in
O(log max) and records a new value in O(log max).

- smaller = count(x − 1)
- larger = (numbers inserted so far) − count(x)

**Size.** 10⁵ insertions with values up to 10⁵: a few million steps.

**Related Fenwick tree counts:** 315 (count smaller numbers after self), 493, 2179.

## Approaches

### 1. Keep a Fenwick tree of the values inserted so far; each insertion costs min(count smaller, count larger)

**Complexity.** O(n log max) time, O(max) space.

<!-- code: fenwick_counts -->

## The general form

*"How many earlier values are below / above x?": a Fenwick tree over the values.*

- 1649 Create Sorted Array through Instructions.
- 315 Count of Smaller Numbers After Self.
- 493 Reverse Pairs.

## Edge cases

- Repeated values (equal ones cost nothing).
- Sorted input (always cost 0).

## Related problems

- 315, 493.
