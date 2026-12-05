## The task

Given a **strictly increasing** array of positive integers, return the length of the longest subsequence that
is *Fibonacci-like* (at least 3 terms, each the sum of the previous two), or 0.

## Background

**Two consecutive terms determine the whole sequence**, forwards and backwards. That suggests both approaches.

**Approach 1: try every starting pair.** For each pair `(a, b)` keep generating `a + b` and checking membership
in a hash set of the values. Because the terms grow at least like the Fibonacci numbers, a chain within values
up to 10⁹ has at most about 43 terms: O(n² log M) set lookups. Since the array is increasing, a larger value
automatically appears later: order is guaranteed.

**Approach 2: DP on the last two terms.** The longest subsequence ending at index `k` is not enough state: the
next term depends on the last **two**. Define

```text
len[j][k] = longest Fibonacci-like subsequence whose last two terms are arr[j], arr[k]
```

The term before `arr[j]` must be `arr[k] − arr[j]`; look its index `i` up in a `value → index` map. If it
exists and `i < j`:

```text
len[j][k] = len[i][j] + 1          (or 3 when (i, j) had no chain yet)
```

O(n²) time. This "state = last two elements" device is the general answer for sequences defined by a
second-order rule: 1027 (longest arithmetic subsequence: `dp[k][difference]`), 446 (arithmetic slices II), 842.

**Why a map and not a scan.** For fixed `(j, k)` the required earlier value is unique; a hash lookup replaces a
third nested loop.

## Approaches

### 1. DP over the last two elements (j, k): the element before them must be arr[k] - arr[j]

**Complexity.** O(n²) time and space.

**Choose it when** asked this question.

<!-- code: dp_on_last_two -->

### 2. For every starting pair, keep adding the two last values while the sum is in the set

**Complexity.** O(n² · log M) time (chains are short), O(n) space.

**Choose it when** a short solution with little memory is wanted.

<!-- code: extend_every_pair -->

## The general form

*Longest subsequence obeying a rule on consecutive terms: put the last term(s) in the DP state.*

| Problem | State |
|---|---|
| 300 Longest Increasing Subsequence | last index |
| 1027 Longest Arithmetic Subsequence | last index and difference |
| 873 Length of Longest Fibonacci Subsequence | last two indices |
| 446 Arithmetic Slices II - Subsequence | last index and difference (counting) |
| 842 Split Array into Fibonacci Sequence | first two numbers fix everything |

## Edge cases

- No triple at all (0).
- A chain that does not start at the first elements.
- Several chains sharing elements.
- Exactly three elements.

## Related problems

- 1027 Longest Arithmetic Subsequence, 842, 300 Longest Increasing Subsequence, 509.
