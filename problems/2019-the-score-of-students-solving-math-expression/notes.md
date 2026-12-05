## The task

An expression of single digits, `+` and `*` must be evaluated with multiplication first. Students' answers score 5
points if correct, 2 points if the answer could come from doing the operations in **some wrong order** (any
bracketing), 0 otherwise. Return the total score.

## Background

**The correct answer:** multiply first, then add.

**Every possible wrong answer: interval DP.** For each stretch of numbers `i..j`, the set of values any bracketing
can give. Choose which operator is applied **last**: combine every value of the left part with every value of the
right part. Values above 1,000 can be dropped (no answer is bigger, and `+`/`*` on non-negative numbers never make
values smaller).

## Approaches

### 1. Evaluate correctly (multiplication first) for 5 points; find every value any bracketing can give with an interval DP (keeping only values up to 1000) for 2 points

**Complexity.** O(k³ · 1000²) in the worst case for `k ≤ 16` numbers, much less in practice.

<!-- code: all_results -->

## The general form

*All values an expression can take under different bracketings: interval DP over "the last operator".*

- 2019 The Score of Students Solving Math Expression.
- 241 Different Ways to Add Parentheses.

## Edge cases

- The correct answer also reachable by a wrong order (5 points, not 2).
- Zeros.

## Related problems

- 241.
