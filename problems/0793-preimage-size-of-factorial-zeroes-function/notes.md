## The task

Let `f(x)` be the number of trailing zeros of `x!`. Given `k`, return how many non-negative integers `x`
satisfy `f(x) = k`.

## Background

**Trailing zeros of a factorial** (problem 172). A trailing zero is a factor 10 = 2 · 5; factors of 2 are
plentiful, so `f(x)` is the exponent of 5 in `x!`:

```text
f(x) = ⌊x / 5⌋ + ⌊x / 25⌋ + ⌊x / 125⌋ + …          (Legendre's formula)
```

**The shape of f.** `f` is **non-decreasing** and changes only at multiples of 5:

```text
x:     0-4   5-9   10-14   15-19   20-24   25-29   30-34
f(x):   0     1      2       3       4       6       7
```

- Between consecutive multiples of 5 the value is constant: each attained value is attained by **exactly 5**
  consecutive integers.
- At a multiple of 25 the value jumps by 2 (by 3 at multiples of 125, …): some values are **skipped** and
  attained by nobody.

So the answer is **always 0 or 5**, and the question is only whether `k` is attained.

**Binary search on a monotone function.** Find the smallest `x` with `f(x) ≥ k`; then `k` is attained iff
`f(x) = k`. An upper bound for the search: `f(5k) ≥ k`, so `x ≤ 5k` (use 64-bit arithmetic: `5k` exceeds
2³¹).

**The counting formulation.** "How many `x` have `f(x) = k`" equals `#{f ≤ k} − #{f ≤ k − 1}`: two boundary
searches and a subtraction. This "difference of two prefix counts" is the standard way to turn "exactly k" into
two monotone questions (992, 930, 1248).

**Which k are skipped?** Exactly those that would require a carry in the "factorial zero" numeral system with
place values 1, 6, 31, 156, … (`(5ⁱ − 1)/4`): digits 0-4 are allowed and a digit 5 marks a skipped value. This
gives an O(log k) test without binary search.

## Approaches

### 1. Binary search the smallest x with at least k trailing zeros; the answer is 5 if it has exactly k, else 0

**Complexity.** O(log k) search steps, each computing `f` in O(log k).

**Choose it when** asked this question.

<!-- code: search_then_check -->

### 2. Count of x with zeros(x) <= k minus count with zeros(x) <= k - 1

**Complexity.** Two searches of the same cost.

**Choose it when** you prefer the generic "exactly = at most − at most" pattern.

<!-- code: difference_of_bounds -->

## The general form

*Invert a monotone function by binary search; "exactly k" as a difference of "at most" counts.*

- 793 Preimage Size of Factorial Zeroes Function.
- 172 Factorial Trailing Zeroes (the function itself).
- 69 Sqrt(x), 367 Valid Perfect Square (inverse of x²).
- 878 Nth Magical Number, 1201 Ugly Number III (inverse of a counting function).
- 992 Subarrays with K Different Integers (exactly k = at most k − at most k − 1).

## Edge cases

- `k = 0` (x = 0 … 4).
- Skipped values (5, 11, 17, 23, 29, 30, …).
- The largest `k` (bounds beyond 32 bits).

## Related problems

- 172 Factorial Trailing Zeroes, 878 Nth Magical Number, 1201 Ugly Number III.
