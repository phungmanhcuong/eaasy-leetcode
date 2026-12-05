## The task

Return the number of **distinct values** obtained as the bitwise OR of a contiguous non-empty subarray.

## Background

There are O(n²) subarrays; with n = 5 · 10⁴ they cannot all be examined. The structure of OR keeps the number
of *different* values small.

**OR only ever gains bits.** Fix the right end `j` and move the left end leftwards: the values
`OR(i … j)` form a chain in which each one contains all the bits of the previous one. Each time the value
changes, at least one new bit is set, and there are only about 30 bits (values up to 10⁹). So

```text
for a fixed end j, the subarrays ending at j have at most ~30 distinct ORs
```

**A frontier set per position.** Let `ending` be the set of ORs of the subarrays that end at index `j − 1`.
For index `j`:

```text
ending_j = { v | arr[j] : v ∈ ending_{j−1} } ∪ { arr[j] }
```

Add every member to the global result set. Each step handles at most 30 values: O(30·n) overall.

**Why not prefix values.** OR has no inverse: `OR(i … j)` cannot be derived from two prefix ORs, so the usual
prefix trick (sums, XOR) does not apply. The "set of results for subarrays ending here" replaces it.

**The same argument works for AND and GCD**: both are monotone as a subarray grows and can change only
O(log max) times: 1521 (find a value of a mysterious function closest to target: AND), 2447 (subarrays with
GCD equal to k), 2411 (smallest subarrays with maximum OR), 1442-style counting.

## Approaches

### 1. Keep the set of ORs of all subarrays ending at the current index; it has at most about 30 members

**Complexity.** O(n · log(max value)) time; the result set has at most that many members.

**Choose it when** asked this question.

<!-- code: frontier_of_ors -->

### 2. Extend every start index and collect the ORs

**Complexity.** O(n²) time (marked slow); the definition.

<!-- code: all_subarrays -->

## The general form

*Monotone, idempotent operations over subarrays (OR, AND, GCD): few distinct values per end point.*

- 898 Bitwise ORs of Subarrays (count distinct ORs).
- 1521 Find a Value of a Mysterious Function Closest to Target (AND).
- 2447 Number of Subarrays With GCD Equal to K, 2654.
- 2411 Smallest Subarrays With Maximum Bitwise OR.
- 560 Subarray Sum Equals K (invertible operation: prefix sums instead).

## Edge cases

- All elements equal (one value).
- Zeros (they change nothing when extended, and 0 itself is a result).
- Elements whose bits are disjoint (many distinct results).

## Related problems

- 1521, 2411, 2447, 560 Subarray Sum Equals K.
