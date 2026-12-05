## The task

Numbers arrive one by one. The *MK average* looks at the last `m` numbers, removes the `k` smallest and the `k`
largest, and returns the average of the rest (rounded down), or −1 if fewer than `m` numbers have arrived.

## Background

**The middle part's sum = (sum of the `m − k` smallest) − (sum of the `k` smallest).** So we need "the sum of the
`t` smallest numbers in the window" quickly.

**Fenwick trees over values.** Values are at most 10⁵. Keep two Fenwick trees indexed by value: one counts how
many copies of each value are in the window, the other adds up their values. Adding or removing a number updates
both in O(log max).

**The sum of the `t` smallest:** walk down the Fenwick tree from the top bit, taking whole blocks of values while
fewer than `t` numbers are taken. The remaining numbers are all copies of the next value.

A queue keeps the last `m` numbers so the oldest can be removed.

**Another way:** three sorted multisets (small, middle, large) kept balanced, which is common in Java with
`TreeMap`.

## Approaches

### 1. Keep the last m numbers in a queue and in two Fenwick trees over values (counts and sums); the middle sum is (sum of the m - k smallest) - (sum of the k smallest), found by walking down the trees

**Complexity.** O(log max) per call, O(max + m) space.

<!-- code: fenwick_window -->

## The general form

*Sums of the smallest t items in a changing collection: Fenwick trees over values (counts and sums).*

- 1825 Finding MK Average.
- 295 Find Median from Data Stream.
- 480 Sliding Window Median.

## Edge cases

- Fewer than `m` numbers (−1).
- Many equal values at the cut points.

## Related problems

- 295, 480.
