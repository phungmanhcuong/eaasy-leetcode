## The task

Alice and Bob have boxes of candy with different totals. They exchange **one box each** so that afterwards
both have the same total. Return the sizes `[a, b]` of the boxes exchanged (an answer is guaranteed; any valid
one is accepted).

## Background

**Algebra first.** If Alice gives `a` and receives `b`:

```text
sumA − a + b = sumB − b + a        ⇔        a − b = (sumA − sumB) / 2
```

So the task is to find a pair `(a, b)`, one from each array, with a **given difference** `delta`: a variant of
two-sum (problem 1) with subtraction and two arrays.

**Hash set.** Put Bob's sizes in a set; for each of Alice's boxes `a`, test whether `a − delta` is there.
O(n + m).

**Sorted two pointers.** Sort both arrays and move a pointer in each: if `a[i] − b[j]` is too small advance
`i`, if too large advance `j`. O(n log n + m log m), O(1) extra memory: the two-array relative of problem 167.

**Why `delta` is an integer.** A valid exchange is guaranteed, which forces `sumA − sumB` to be even.

**The lesson.** Translate the requirement into an equation, isolate what one side must contribute, and the
problem turns into a lookup. The same move reduces 1 (two sum), 560 (subarray sum = k via prefix sums), 454
(4-sum II) and 2395 to hash-table queries.

**Checking.** Several pairs can be valid, so the tests verify that the returned sizes exist in the right
arrays and equalise the totals.

## Approaches

### 1. The two boxes must differ by half the difference of the totals; look the partner up in a set

**Complexity.** O(n + m) time, O(m) space.

**Choose it when** asked this question.

<!-- code: difference_and_set -->

### 2. Sort both arrays and walk two pointers towards the required difference

**Complexity.** O(n log n + m log m) time, O(1) extra space.

**Choose it when** extra memory is to be avoided.

<!-- code: sort_and_two_pointers -->

## The general form

See the two-sum table in [problem 653](../0653-two-sum-iv-input-is-a-bst/README.md).

- 888 Fair Candy Swap (a fixed difference across two arrays).
- 1 Two Sum, 167 Two Sum II.
- 532 K-diff Pairs in an Array, 2006 Count Number of Pairs With Absolute Difference K.
- 454 4Sum II (sums of pairs from two groups).
- 1385 Find the Distance Value Between Two Arrays.

## Edge cases

- One box each.
- Alice has more candy (positive delta) or less (negative delta).
- Duplicate sizes; several valid pairs.

## Related problems

- 1 Two Sum, 167 Two Sum II, 532 K-diff Pairs in an Array.
