## The task

Group `2n` integers into `n` pairs so that the sum of the **smaller element of each pair** is as large as
possible. Return that sum.

## Background

**The greedy answer: sort and pair neighbours.** After sorting, pair `(a₀, a₁), (a₂, a₃), …`; the sum of the
minima is `a₀ + a₂ + a₄ + …`.

**Why this is optimal (exchange argument).** Every pair "wastes" its larger element: only the minimum counts.
Consider the smallest element `a₀`: it is the minimum of whatever pair it is in, and its partner is wasted. To
waste as little as possible, its partner should be the **smallest available**, `a₁`. Formally: in any pairing,
if `a₀` is paired with some `x > a₁` and `a₁` with `y`, then re-pairing as `(a₀, a₁)` and `(x, y)` changes the
sum from `a₀ + a₁` to `a₀ + min(x, y) ≥ a₀ + a₁`. So some optimal solution pairs the two smallest; remove them
and repeat.

**A second view.** The sum of minima equals `(total − Σ |pair differences|) / 2`. The total is fixed, so the
goal is to minimise the sum of differences within pairs, which adjacent pairing in sorted order achieves.

**Without comparison sorting.** Values lie in `[−10⁴, 10⁴]`: count them in an array of 20 001 cells and walk
the cells in order, taking the elements at even sorted positions. O(n + V). The only care is the parity
carried from one value to the next when a value has an odd number of copies.

## Approaches

### 1. Sort and add the elements at even positions

**Complexity.** O(n log n) time.

**Choose it when** asked this question.

<!-- code: sort_take_every_second -->

### 2. Count the values; walk the range, taking every second element

**Complexity.** O(n + V) time, O(V) space for the value range.

**Choose it when** linear time is requested and the value range is small.

<!-- code: counting_sort -->

## The general form

*Pairing problems settled by sorting and an exchange argument:*

| Problem | Objective | Pairing |
|---|---|---|
| 561 Array Partition | maximise Σ min | neighbours in sorted order |
| 1877 Minimize Maximum Pair Sum in Array | minimise the largest pair sum | smallest with largest |
| 881 Boats to Save People | fewest boats under a weight limit | lightest with heaviest when they fit |
| 455 Assign Cookies, 2037 Minimum Moves to Seat Everyone | match two sorted lists | i-th with i-th |
| 1984 Minimum Difference Between Highest and Lowest of K Scores | best window of k | consecutive in sorted order |

## Edge cases

- A single pair.
- Negative numbers.
- Many equal values (an odd number of copies shifts the parity for the next value).

## Related problems

- 1877 Minimize Maximum Pair Sum in Array, 881 Boats to Save People, 455 Assign Cookies, 2037.
