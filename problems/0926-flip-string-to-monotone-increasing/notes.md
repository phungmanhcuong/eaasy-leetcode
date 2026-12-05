## The task

A binary string is *monotone increasing* if it is some zeros followed by some ones (either part may be
empty). Return the minimum number of flips to make the string monotone increasing.

## Background

**View 1: choose the split point.** The target is `0…01…1` with the boundary at some position `p`. The cost
is

```text
(ones among the first p characters) + (zeros among the rest)
```

Sweep `p` from 0 to `n` maintaining both counts: O(n).

**View 2: a two-state DP compressed into two numbers.** Process characters left to right keeping

- `ones` = number of ones so far (= cost of making the prefix **all zeros**);
- `flips` = minimum cost of making the prefix monotone.

A new `1` keeps any monotone prefix monotone: cost unchanged. A new `0` leaves two options: flip it to `1`
(`flips + 1`), or keep it, which forces the whole prefix to be zeros (`ones`):

```text
flips = min(flips + 1, ones)
```

**Why the two views agree.** `flips` after position `i` is the minimum over split points `p ≤ i + 1`; the
recurrence adds the new split point "everything so far is zero".

**The same skeleton** *"minimum changes so that the string has the form A…AB…B"* solves 1653 (minimum
deletions to make a string balanced: literally the same recurrence with deletions), 2222-style counts, and
with three segments 1525-style problems.

## Approaches

### 1. One pass: at each 0 either flip it or flip all ones seen so far

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: one_pass_dp -->

### 2. Try every split point: ones on the left plus zeros on the right

**Complexity.** O(n) time, O(1) space.

**Choose it when** the split-point argument is easier to explain.

<!-- code: split_point -->

## The general form

*Make a sequence "left block then right block" at minimum cost: scan split points with prefix counts.*

- 926 Flip String to Monotone Increasing.
- 1653 Minimum Deletions to Make String Balanced.
- 2483 Minimum Penalty for a Shop (the best closing hour).
- 1422 Maximum Score After Splitting a String.
- 2167 Minimum Time to Remove All Cars Containing Illegal Goods.

## Edge cases

- Already monotone (0).
- All zeros or all ones (0).
- Decreasing strings such as `1100` (flip the smaller block).
- The boundary at either end.

## Related problems

- 1653, 2483, 1422, 121 Best Time to Buy and Sell Stock (running best over a prefix).
