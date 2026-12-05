## The task

`countUniqueChars(t)` is the number of characters that occur **exactly once** in `t`. Return the sum of
`countUniqueChars(t)` over **all substrings** `t` of `s` (substrings at different positions count separately).

## Background

There are O(n²) substrings: too many to examine. **Swap the order of summation**: instead of asking each
substring how many unique characters it has, ask each **character occurrence** in how many substrings it is
unique.

**Contribution of one occurrence.** Let `i` be a position, `prev` the previous position with the same letter
(−1 if none) and `next` the next one (`n` if none). `s[i]` is the only copy of its letter in a substring
`[l, r]` exactly when

```text
prev < l ≤ i     and     i ≤ r < next
```

That is `(i − prev)` choices for `l` and `(next − i)` for `r`:

```text
answer = Σ over positions i of   (i − prev[i]) · (next[i] − i)
```

One pass per letter over its positions (padded with −1 and `n`), O(n) in total.

**The same sum, organised by the right end.** Let `current` be the sum of unique counts over all substrings
**ending at `i`**. Appending `s[i] = c` to the substrings ending at `i − 1`:

- those starting after the last `c` gain a unique letter: `+ (i − last)`;
- those starting between the previous two copies of `c` had `c` unique and lose it: `− (last − before)`.

Add `current` to the answer at every step. O(1) memory per letter.

**"Contribution" technique.** *Sum over all subarrays of f = Σ over elements of (how many subarrays the
element contributes to)*: the standard way to defeat O(n²) enumeration: 907 (sum of subarray minimums), 2104
(subarray ranges), 1856, 2262 (total appeal of a string: the "at least once" version of this problem), 891.

## Approaches

### 1. Each occurrence is the unique one in (i - prev) * (next - i) substrings

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: contribution_per_occurrence -->

### 2. Maintain the total for substrings ending at i from the last two positions of the letter

**Complexity.** O(n) time, O(1) space (per-letter state).

**Choose it when** a streaming formulation is wanted.

<!-- code: running_sum_by_end -->

## The general form

*Sum of a statistic over all substrings / subarrays: count, for each element, the ranges where it matters.*

| Problem | An element contributes to the ranges where it is … |
|---|---|
| 828 Count Unique Characters of All Substrings | the only copy of its letter |
| 2262 Total Appeal of A String | the first copy of its letter |
| 907 Sum of Subarray Minimums | the minimum (previous / next smaller) |
| 2104 Sum of Subarray Ranges | the maximum and the minimum |
| 1856 Maximum Subarray Min-Product | the minimum, with prefix sums |

## Edge cases

- All letters equal (each substring of length 1 contributes 1: the answer is n).
- All letters different (every character is unique everywhere).
- First and last occurrences (the sentinels −1 and n).

## Related problems

- 2262 Total Appeal of A String, 907 Sum of Subarray Minimums, 2104, 3.
