## The task

Return the length of the longest **arithmetic subsequence** of an array (not necessarily contiguous; the
difference between consecutive chosen elements is constant).

## Background

**LIS-style DP needs one more dimension.** For the longest increasing subsequence the state "ends at index
`i`" suffices. Here, whether an element can extend a subsequence depends on the **common difference**, so
the difference joins the state:

```text
length[i][d] = longest arithmetic subsequence ending at index i with difference d
length[i][d] = max over j < i with nums[i] − nums[j] = d of  length[j][d] + 1        (default length[j][d] = 1)
```

Every pair `(j, i)` is one transition: O(n²) time. For each `i`, only the differences actually produced by
some `j` are stored: a hash map per index, or an array indexed by `d + 500` since values lie in `[0, 500]`.

**Alternative state: the last two indices.** A progression is fixed by its last two elements; the element
before them must have the value `2 · nums[j] − nums[k]`, and the best choice is its **latest** occurrence
before `j` (a later predecessor allows a superset of earlier chains). The same DP solves 873 (longest
Fibonacci-like subsequence), where the predecessor is `nums[k] − nums[j]`.

**Contrast.** 413 / 446 count arithmetic **slices** / subsequences (446 uses the same `(index, difference)`
tables for counting); 1218 fixes the difference in advance, which reduces the state to "last value" and the
time to O(n).

## Approaches

### 1. For every index a table: common difference -> longest arithmetic subsequence ending there

**Complexity.** O(n²) time and space.

**Choose it when** asked this question.

<!-- code: dp_by_index_and_difference -->

### 2. DP on the last two elements: the element before them is determined, look up its latest position

**Complexity.** O(n²) time and space.

**Choose it when** relating the problem to 873.

<!-- code: dp_by_last_two_indices -->

## The general form

*Longest subsequence in which each element is determined by the previous ones:*

| Problem | State |
|---|---|
| 300 Longest Increasing Subsequence | last index |
| 1218 Longest Arithmetic Subsequence of Given Difference | last value |
| 1027 Longest Arithmetic Subsequence | last index + difference |
| 873 Length of Longest Fibonacci Subsequence | last two indices |
| 446 Arithmetic Slices II - Subsequence | last index + difference (counting) |

## Edge cases

- Two elements (2).
- All equal (difference 0: the whole array).
- Negative differences.
- Duplicated values inside a progression.

## Related problems

- 1218, 873, 446, 300 Longest Increasing Subsequence.
