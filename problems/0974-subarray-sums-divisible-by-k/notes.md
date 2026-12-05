## The task

Count the non-empty subarrays whose sum is divisible by `k`.

## Background

**Prefix sums modulo k.** With `P[i]` the sum of the first `i` elements,

```text
sum(i … j−1) = P[j] − P[i]   is divisible by k   ⇔   P[i] ≡ P[j]  (mod k)
```

So the answer is the number of **pairs of prefixes with equal remainder** (including the empty prefix,
remainder 0). Scan once, keeping a count per remainder: each new prefix pairs with all earlier ones of the
same remainder.

```text
seen[0] = 1
for x: r = (r + x) mod k;  count += seen[r];  seen[r] += 1
```

Equivalently, at the end: `Σ C(seen[r], 2)`.

**Negative numbers and the modulo operator.** In Java, C and C++ the result of `%` takes the sign of the
dividend: `−1 % 5 = −1`. The remainder must be normalised into `0 … k − 1`: `((r % k) + k) % k`. Python's `%`
already returns a non-negative result for positive `k`. Forgetting this gives a negative array index or
splits one residue class in two.

**Relation to 560** (subarray sum equals K): the same prefix-count idea, with "equal remainder" in place of
"difference equals K". Only `k` counters are needed instead of a hash map.

**Variants.** 523 (does a divisible subarray of length ≥ 2 exist: store the first index per remainder), 1590
(remove the shortest subarray to make the rest divisible), 1010 (pairs of songs with total divisible by 60),
2575.

## Approaches

### 1. Count prefix sums by remainder modulo k: every pair of prefixes with the same remainder bounds a divisible subarray

**Complexity.** O(n + k) time, O(k) space.

<!-- code: remainder_counts -->

## The general form

See the table in [problem 930](../0930-binary-subarrays-with-sum/README.md): counting subarrays through a
map of prefix values.

- 974 Subarray Sums Divisible by K (equal remainders).
- 560 Subarray Sum Equals K (difference K).
- 523 Continuous Subarray Sum (existence, length ≥ 2).
- 1590 Make Sum Divisible by P (shortest subarray with a given remainder).
- 1010 Pairs of Songs With Total Durations Divisible by 60 (pairs instead of subarrays).

## Edge cases

- Negative prefix sums (normalise the remainder).
- Zeros (many divisible subarrays).
- `k = 1` (all `n(n + 1)/2` subarrays).
- No divisible subarray.

## Related problems

- 560 Subarray Sum Equals K, 523 Continuous Subarray Sum, 1590, 1010.
