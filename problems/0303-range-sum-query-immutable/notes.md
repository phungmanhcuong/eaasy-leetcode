## The task

An integer array is given once. Answer many queries `sumRange(left, right)`: the sum of the elements from index
`left` to index `right`, inclusive.

## Background

**Prefix sums: pay once, answer in O(1).** Summing the range for each query costs O(n) per query. Because the
array never changes, the work can be moved to a one-time preparation. Store the running totals

```text
prefix[i] = nums[0] + nums[1] + … + nums[i − 1]          prefix[0] = 0
```

Any range sum is then the difference of two of them:

```text
sum(left … right) = prefix[right + 1] − prefix[left]
```

"Everything up to `right`" minus "everything before `left`". This works because addition has an **inverse**
(subtraction); the same trick works for XOR, and for products when there are no zeros, and **not** for minimum,
maximum or gcd, which need other structures (sparse tables, segment trees).

**The extra leading zero.** Defining `prefix` with length `n + 1` and `prefix[0] = 0` (the sum of nothing)
removes the special case `left = 0`. Half-open thinking helps: `prefix[i]` is the sum of the half-open range
`[0, i)`, and `sum[left, right + 1) = prefix[right + 1] − prefix[left]`.

**A design point.** This is a class because the data outlives a single call: the constructor does the O(n)
preparation, and every later call benefits. Deciding *when* to pay is the essence of preprocessing questions.
If the array could change, each update would invalidate up to `n` prefix values: that is problem 307, solved
with a Fenwick tree or a segment tree (O(log n) for both operations).

## Approaches

### 1. Prefix sums built once; each query is one subtraction

**Complexity.** O(n) time and space to build, O(1) per query.

<!-- code: prefix_sums -->

## The general form

*Range queries on fixed data by differences of prefix aggregates:*

| Problem | Prefix of |
|---|---|
| 303 Range Sum Query - Immutable | sums |
| 304 Range Sum Query 2D - Immutable | sums over rectangles (inclusion-exclusion) |
| 560 Subarray Sum Equals K, 974, 523 | sums, looked up in a hash map |
| 1310 XOR Queries of a Subarray | XOR |
| 2559 Count Vowel Strings in Ranges, 1177 | counts per position / per letter |
| 238 Product of Array Except Self | prefix and suffix products (no inverse needed) |
| 370 Range Addition, 1109 Corporate Flight Bookings | the inverse idea: a **difference array** for range updates |
| 307 Range Sum Query - Mutable | Fenwick tree: prefix sums that survive updates |

## Edge cases

- A range starting at index 0.
- A range of a single element.
- Negative values.

## Related problems

- 304 Range Sum Query 2D - Immutable, 307 Range Sum Query - Mutable, 560 Subarray Sum Equals K, 238 Product of
  Array Except Self.
