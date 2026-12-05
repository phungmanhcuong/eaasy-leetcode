## The task

Design a structure over an integer array with two operations, both called many times: `update(index, val)` sets
one element, and `sumRange(left, right)` returns the sum of a range.

## Background

**The tension.** Two simple structures each make one operation cheap and the other expensive:

| Structure | update | sumRange |
|---|---|---|
| the plain array | O(1) | O(n) |
| prefix sums (problem 303) | O(n): all later prefixes change | O(1) |

With many calls of both kinds, either choice is O(n) per call overall. The solution is a structure in which a
value belongs to only **a few** stored sums, and a range is made of only **a few** stored sums. Three classic
answers:

**1. Square-root decomposition.** Cut the array into blocks of about √n elements and store each block's sum. An
update touches one element and one block sum: O(1). A range is at most two partial blocks plus whole blocks in
between: O(√n). Simple, and enough for many problems.

**2. Segment tree.** A binary tree whose leaves are the elements and whose inner nodes store the sum of their
two children. An update recomputes the leaf's ancestors (log n nodes); a range is covered by O(log n) nodes.
The iterative layout used here stores the tree in an array of size 2n: leaves at positions `n … 2n−1`, the
parent of `i` at `i / 2`. Segment trees work for **any associative operation** (min, max, gcd, matrix product)
and extend to range updates with lazy propagation.

**3. Fenwick tree (binary indexed tree).** The most compact structure for prefix sums under updates. Position
`i` (1-based) stores the sum of the `lowbit(i)` elements ending at `i`, where `lowbit(i) = i & −i` is the lowest
set bit:

```text
index (binary):   1(0001)  2(0010)  3(0011)  4(0100)  5(0101)  6(0110)  7(0111)  8(1000)
covers elements:  1        1-2      3        1-4      5        5-6      7        1-8
```

- **prefix(i):** add `tree[i]`, then strip the lowest set bit (`i −= i & −i`) and repeat: the ranges are
  disjoint and together cover `1 … i`. One step per set bit: O(log n).
- **update(i, delta):** add `delta` to `tree[i]`, then move to the next node whose range contains `i`
  (`i += i & −i`): O(log n).
- a range sum is `prefix(right + 1) − prefix(left)`, as with plain prefix sums.

It needs an inverse for the operation (to subtract prefixes and to turn "set" into "add the difference"), which
sums have. The original values are kept in a separate array so that an update can compute its delta.

## Approaches

### 1. Fenwick tree (binary indexed tree)

**Complexity.** O(n) to build, O(log n) per update and per query, O(n) memory.

**Choose it when** the operation is a sum (or anything with an inverse): the shortest code of the three.

<!-- code: fenwick_tree -->

### 2. Iterative segment tree

**Complexity.** O(n) to build, O(log n) per update and per query, 2n cells.

**Choose it when** the operation has no inverse (minimum, maximum, gcd), or range updates are coming.

<!-- code: segment_tree -->

### 3. Blocks of size sqrt(n)

**Complexity.** O(1) per update, O(√n) per query.

**Choose it when** updates dominate, or a quick and robust solution is enough.

<!-- code: sqrt_blocks -->

## The general form

*Point updates and range queries on a sequence:*

| Problem | Structure |
|---|---|
| 307 Range Sum Query - Mutable | Fenwick or segment tree |
| 308 Range Sum Query 2D - Mutable | 2-D Fenwick tree |
| 315 Count of Smaller Numbers After Self, 493 Reverse Pairs, 327 Count of Range Sum | Fenwick tree over (compressed) values |
| 699 Falling Squares, 732 My Calendar III, 218 The Skyline Problem | segment tree with range updates |
| 2407 Longest Increasing Subsequence II | segment tree storing maxima |
| 1649 Create Sorted Array through Instructions | Fenwick tree as a counter of values |

## Edge cases

- An array of one element.
- Updating an element to the value it already has.
- Repeated updates of one index.
- Lengths that are not powers of two (both trees handle them without padding).

## Related problems

- 303 Range Sum Query - Immutable, 308 Range Sum Query 2D - Mutable, 315 Count of Smaller Numbers After Self,
  699 Falling Squares.
