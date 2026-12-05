## The task

A number between 1 and `n` is chosen. You guess; a wrong guess `x` costs `x` dollars and you are told whether
the number is higher or lower. Return the smallest amount of money that **guarantees** a win whatever the number
is.

## Background

**Not binary search.** Problem 374 minimises the *number* of guesses, and the middle is optimal. Here a guess
costs its **value**, so guessing high numbers is expensive, and the best first guess is shifted towards the
upper end. For n = 10 the answer is 16 (first guess 7), while plain binary search would risk 5 + 8 + 9 = 22.

**"Guarantees" means worst case: minimax.** Think of an adversary who answers in the way that costs you most.
For candidates `lo … hi`:

- you choose the guess `g` (you **minimise**);
- the adversary decides whether the number is below or above `g` (it **maximises** over the two sides);
- you pay `g` and continue in the chosen side.

```text
cost(lo, hi) = 0                                                        if lo ≥ hi
cost(lo, hi) = min over g in lo…hi of   g + max( cost(lo, g−1), cost(g+1, hi) )
```

With one candidate left the guess is certainly right and costs nothing. The states are **intervals** of
consecutive candidates: O(n²) of them, O(n) choices each: an interval DP (problem 312's family), filled by
increasing length or memoised.

**`max`, not `+`.** Only one side is ever explored (the number is in one of them), so the two sub-costs are not
added: the worse one counts. Compare with problem 312 or matrix-chain problems, where both parts must be
processed and the costs add.

**A pruning.** A first guess in the lower half is never strictly better than one in the upper half: the right
side is both larger in count and made of more expensive numbers, so shrinking it dominates. Starting the loop
at the midpoint halves the work; the plain loop over all guesses is equally correct.

**The pattern of adversarial problems:** "minimise the cost in the worst case" = `min` over my choices of the
`max` over the outcomes. The same shape solves 887 (egg drop) and many game DPs.

## Approaches

### 1. Interval DP: cost(lo, hi) = min over the first guess of guess + the worse side

**Complexity.** O(n³) time (n ≤ 200: a few million steps), O(n²) space.

**Choose it when** asked this question.

<!-- code: interval_dp -->

### 2. The same recurrence, top-down with memo

**Complexity.** O(n³) time, O(n²) space plus recursion.

**Choose it when** deriving the recurrence.

<!-- code: memo_recursion -->

## The general form

See the interval-DP table in [problem 312](../0312-burst-balloons/README.md) and the game table in
[problem 292](../0292-nim-game/README.md). Minimax over a range:

- 375 Guess Number Higher or Lower II (cost = the guess; worst side).
- 887 Super Egg Drop, 1884 (cost = one trial; worst of "breaks" and "survives").
- 486 Predict the Winner, 877 Stone Game (two players alternate: maximise the score difference).
- 1130 Minimum Cost Tree From Leaf Values, 1039 (costs add: plain interval DP without an adversary).

## Edge cases

- n = 1 (no guess can be wrong: 0).
- n = 2 (guess 1: at most 1 dollar).
- Ranges of two or three candidates as base cases of the recursion.

## Related problems

- 374 Guess Number Higher or Lower, 887 Super Egg Drop, 312 Burst Balloons, 486 Predict the Winner.
