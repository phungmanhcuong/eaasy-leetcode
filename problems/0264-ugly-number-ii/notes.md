## The task

Return the n-th ugly number: the n-th positive integer (in increasing order, starting with 1) whose prime
factors are only 2, 3 and 5.

## Background

**Generate, do not test.** Checking 1, 2, 3, … with problem 263 until `n` ugly numbers are found is hopeless:
the 1690th ugly number is above two billion. Ugly numbers must be **produced directly, in increasing order**.

**Every ugly number except 1 is a smaller ugly number times 2, 3 or 5.** So the sequence generates itself: the
set of ugly numbers is `{1}` together with `2·U`, `3·U` and `5·U`, where `U` is the sequence itself. The three
derived sequences are each **sorted** (a sorted sequence times a constant), and the full sequence is their
**merge**, with duplicates removed.

**Three pointers = a 3-way merge of streams that are still being written.** Keep an index into the sequence for
each factor: `ugly[i2]·2` is the smallest "times 2" candidate not yet used, and likewise for 3 and 5. The next
ugly number is the smallest of the three candidates; then advance the pointer(s) that produced it.

```text
ugly:  1  2  3  4  5  6  8  9  10  12 …
next = min(ugly[i2]·2, ugly[i3]·3, ugly[i5]·5)
```

**Duplicates.** 6 arises as `3·2` and as `2·3`. When the minimum is produced by more than one stream, **all** of
them must advance (three separate `if`s, not `else if`); otherwise 6 would be emitted twice.

It is a merge like problem 23 (k sorted lists) with a twist: the lists are defined in terms of the output. The
array is a DP table in which each entry is derived from earlier entries.

**The heap formulation.** The same "smallest candidate next" idea without the pointer insight: keep a min-heap of
candidates; pop the smallest `x`, push `2x, 3x, 5x`. A set prevents pushing a value twice. O(n log n), more
memory, and candidates run ahead of the answer (use 64-bit values), but it generalises to any rule for
generating successors.

## Approaches

### 1. Merge three sorted streams (×2, ×3, ×5) with three pointers

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: three_pointers -->

### 2. Min-heap of candidates with a seen-set

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** the pointer argument does not come to mind, or the set of factors is large (problem 313 uses
k pointers or a heap).

<!-- code: min_heap -->

## The general form

*Produce the elements of a set in increasing order when each element generates successors:* a k-way merge (see
the table in problem 23).

- 264 Ugly Number II (factors 2, 3, 5), 313 Super Ugly Number (any list of primes).
- 373 Find K Pairs with Smallest Sums, 378 Kth Smallest in a Sorted Matrix, 719 Find K-th Smallest Pair
  Distance: the candidates form a grid sorted in both directions.
- 786 K-th Smallest Prime Fraction, 2386 Find the K-Sum of an Array: heap over a successor rule.
- 1201 Ugly Number III (divisible by a, b **or** c): a different tool, binary search on the answer with
  inclusion-exclusion.

## Edge cases

- n = 1 (the answer is 1).
- Values with several representations (6, 10, 15, 30): counted once.
- The largest n (the answer is close to the 32-bit limit; heap candidates exceed it).

## Related problems

- 263 Ugly Number, 313 Super Ugly Number, 23 Merge k Sorted Lists, 373 Find K Pairs with Smallest Sums.
