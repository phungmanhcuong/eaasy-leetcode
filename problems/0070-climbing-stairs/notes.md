## The task

A staircase has `n` steps. Each move climbs 1 or 2 steps. In how many different ways can the top be reached?

## Background

**The first dynamic programming problem.** Classify the ways by their **last move**: it was a single step (from
step `n − 1`) or a double step (from step `n − 2`). The two groups are disjoint and cover everything, so

```text
ways(n) = ways(n − 1) + ways(n − 2),      ways(0) = 1, ways(1) = 1
```

These are the Fibonacci numbers. The method, not the answer, is what generalises; it is the recipe for every DP:

1. **State:** what describes a sub-problem? (the step I stand on)
2. **Transition:** how does a state follow from smaller ones? (the last move)
3. **Base cases:** the smallest states. (`ways(0) = 1`: one way to do nothing)
4. **Order:** compute states so that what a state needs is ready. (increasing `n`)

**Why plain recursion is too slow.** The recursive formula calls itself twice, and the two calls repeat each
other's work: `ways(n − 2)` is computed in both branches. The number of calls is itself about Fibonacci(n):
exponential. There are only `n` distinct sub-problems, so *remembering* results (memoisation) or computing them
in order (tabulation) makes it linear.

**Why two variables suffice.** A state depends only on the previous two. Keep those two and roll forward.

**Faster than linear.** A linear recurrence can be written as a matrix product,

```text
[ways(k+1)]   [1 1] [ways(k)  ]
[ways(k)  ] = [1 0] [ways(k−1)]
```

so `ways(n)` is an entry of the n-th power of a fixed matrix, and powers are computed in O(log n) by repeated
squaring (problem 50).

## Approaches

### 1. Bottom-up with two variables

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question.

<!-- code: two_variables -->

### 2. Recursion with memo

The recurrence as written, with a table so that each `n` is computed once.

**Complexity.** Time O(n), space O(n) for the table and the call stack.

**Choose it when** deriving a DP for the first time: write the recursion, add the memo, and only then convert to
a loop if needed.

<!-- code: memo_recursion -->

### 3. Power of a 2 × 2 matrix

**Complexity.** O(log n) matrix multiplications of constant size.

**Choose it when** `n` is huge (10¹⁸, with the result taken modulo a prime), as in 509 / 1137 with big indices or
1220 Count Vowels Permutation at scale. For n ≤ 45 it is a demonstration.

<!-- code: matrix_power -->

## The general form

*Count the ways to reach a position when the last move comes from a fixed set:* `ways(n) = Σ ways(n − s)` over the
allowed step sizes `s`.

| Problem | Twist |
|---|---|
| 70 Climbing Stairs | steps {1, 2} |
| 746 Min Cost Climbing Stairs | `min` instead of sum |
| 198 House Robber | take or skip: `max(prev, prev2 + value)` |
| 91 Decode Ways | steps of 1 or 2 characters, each with a validity test |
| 377 Combination Sum IV, 518 Coin Change II | arbitrary step sets; order matters / does not |
| 62 Unique Paths | the same idea in two dimensions |

## Edge cases

- n = 1 and n = 2.
- n = 45: the largest input, 1 836 311 903, just inside the 32-bit range.

## Related problems

- 509 Fibonacci Number, 746 Min Cost Climbing Stairs, 198 House Robber, 91 Decode Ways, 1137 N-th Tribonacci.
