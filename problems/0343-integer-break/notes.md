## The task

Break a positive integer `n` (2 ≤ n ≤ 58) into a sum of **at least two** positive integers so that the product
of the parts is as large as possible. Return that product.

## Background

**The DP.** Let `best[i]` be the best product for `i` broken into at least two parts. Choose the first part `f`;
the remainder `i − f` is either left **whole** or broken further:

```text
best[i] = max over f = 1 … i−1 of   f · max(i − f, best[i − f])
```

The inner `max` is the subtle point: `best[r]` *forces* a break, and for small `r` breaking is harmful
(`best[3] = 2 < 3`), so the unbroken remainder must be allowed as well.

**The mathematics: use threes.** Three observations settle the structure of an optimal break:

1. **No part is 1** (when n > 3): merging a 1 into another part increases the product (`1 · x < x + 1`).
2. **No part is 5 or more:** a part `x ≥ 5` can be split into `3` and `x − 3` with `3(x − 3) > x`. A part 4 can
   be replaced by 2 + 2 with the same product. So only **2s and 3s** are needed.
3. **At most two 2s:** three 2s can be exchanged for two 3s (`2·2·2 = 8 < 9 = 3·3`, same sum 6).

Therefore: take as many 3s as possible, and fix the remainder:

| n mod 3 | Break | Product |
|---|---|---|
| 0 | all 3s | 3^(n/3) |
| 1 | one 3 fewer, plus 2 + 2 | 3^(n/3 − 1) · 4 |
| 2 | all 3s and one 2 | 3^(n/3) · 2 |

The cases n = 2 and n = 3 are special only because a break is compulsory: `1·1 = 1` and `1·2 = 2`.

**Why 3?** For a fixed sum, a product of equal real parts `x` is `x^(n/x)`, maximal at `x = e ≈ 2.718`; the
nearest integer is 3. The exchange arguments above are the integer proof.

**The method.** Solve small cases with the DP, notice that the optimal parts are always 2s and 3s, then prove
it with exchange arguments. Many "maximise a product / minimise a cost" puzzles yield to the same sequence.

## Approaches

### 1. Use as many 3s as possible; fix a remainder of 1 by using 2 + 2

**Complexity.** O(log n) for the power (or O(n/3) with the simple loop); O(1) space.

**Choose it when** you can give the exchange argument.

<!-- code: threes -->

### 2. DP: best product for every number, trying every first part

**Complexity.** O(n²) time, O(n) space; n ≤ 58.

**Choose it when** asked this question without the insight; it needs no proof.

<!-- code: dp -->

## The general form

*Split a quantity into parts to optimise a function of the parts:*

- 343 Integer Break, 1808 Maximize Number of Nice Divisors (the same "threes" rule with modular
  exponentiation for huge n).
- 279 Perfect Squares, 322 Coin Change (fewest parts from an allowed set: knapsack DP).
- 1547 Minimum Cost to Cut a Stick, 312 (the order of splitting matters: interval DP).
- 2439 / 410 Split Array Largest Sum (minimise the largest part: binary search on the answer).

## Edge cases

- n = 2 and n = 3 (the compulsory break makes the answer smaller than n).
- n mod 3 = 1 (use 2 + 2, not 3 + 1).
- n = 58 (the product is about 1.5·10⁹ and still fits in 32 bits).

## Related problems

- 1808 Maximize Number of Nice Divisors, 279 Perfect Squares, 50 Pow(x, n), 322 Coin Change.
