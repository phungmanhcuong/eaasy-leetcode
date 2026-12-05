## The task

Count the **subsequences** (not necessarily contiguous) of an array that are arithmetic: at least three
elements with a constant difference between consecutive elements. Equal values at different positions are
different elements.

## Background

Problem 413 counted contiguous slices with one running counter. For subsequences the previous element can be
anywhere, and the difference is not determined by position: the DP state needs both.

**State: (last index, common difference).** Let `weak[i][d]` be the number of subsequences that **end at index
`i`** with difference `d` and have **length ≥ 2** ("weak" arithmetic sequences: pairs are included). Pairs are
not answers themselves, but every longer sequence grows out of one, and including them makes the recurrence
uniform.

**Transition.** For every earlier index `j`, let `d = nums[i] − nums[j]`. Appending `nums[i]`:

- to each of the `weak[j][d]` sequences ending at `j` gives a sequence of length ≥ 3: **all of these are
  answers** → `total += weak[j][d]`;
- the same sequences, plus the new pair `(j, i)`, are weak sequences ending at `i`:
  `weak[i][d] += weak[j][d] + 1`.

Counting at the moment a sequence reaches length 3 or more, and never counting the pairs, is the whole trick.
`[2, 4, 6, 8, 10]` gives 7: three of length 3 with difference 2, two of length 4, one of length 5, and
`2, 6, 10`.

**Why a hash map per index.** Differences are arbitrary numbers (up to 2³² in size), so the second dimension
cannot be an array; each index keeps a map with at most `i` entries. Total O(n²) time and memory (n ≤ 1000).

**Overflow.** `nums[i] − nums[j]` can exceed 32 bits (`2·10⁹ − (−2·10⁹)`): compute the difference in 64 bits,
or two different pairs could appear to have the same difference.

**The pattern.** *Subsequence DP where the next element depends on the last two:* index the state by the last
element and the quantity that constrains the next one. The same design handles 1027 (longest arithmetic
subsequence), 873 (longest Fibonacci-like subsequence: state = last two indices) and 1218.

## Approaches

### 1. For each index, a map from difference to the number of weak sequences ending there

**Complexity.** O(n²) time and space.

<!-- code: dp_difference_maps -->

## The general form

*Arithmetic and other recurrence-defined subsequences:*

| Problem | Asked for | State |
|---|---|---|
| 413 Arithmetic Slices | count, contiguous | one counter |
| 446 Arithmetic Slices II - Subsequence | count, any positions | (last index, difference) → count |
| 1027 Longest Arithmetic Subsequence | longest | (last index, difference) → length |
| 1218 Longest Arithmetic Subsequence of Given Difference | longest, fixed difference | last value → length |
| 873 Length of Longest Fibonacci Subsequence | longest, x + y = z | (last two indices) → length |

## Edge cases

- Fewer than three elements.
- All elements equal (every subset of size ≥ 3 counts: 2ⁿ − 1 − n − C(n, 2)).
- Duplicates that multiply the number of choices.
- Differences that overflow 32 bits.

## Related problems

- 413 Arithmetic Slices, 1027 Longest Arithmetic Subsequence, 873 Length of Longest Fibonacci Subsequence, 1218.
