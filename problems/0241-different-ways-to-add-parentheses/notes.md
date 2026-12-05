## The task

An expression contains numbers and the operators `+`, `-`, `*`. Return every result that can be obtained by
adding parentheses in all possible ways (the order of the numbers is fixed). Equal results from different
groupings are all listed.

## Background

**A fully parenthesised expression has a last operation.** Whatever the grouping, exactly one operator is
applied last; it combines the value of everything to its left with the value of everything to its right:

```text
2 * 3 - 4 * 5        last operator '-' :   (2 * 3)  -  (4 * 5)
                     last operator '*' (first) :   2  *  (3 - 4 * 5)        and so on
```

So the set of all results is

```text
results(expr) = for each operator position i:
                    { a op b :  a in results(left of i),  b in results(right of i) }
results(number) = { the number }
```

**This is the "choose the root" recursion** of problems 95 and 96: an expression tree is determined by its root
operator and two independent sub-trees. The number of groupings of `k` operators is the **Catalan number**
C(k) (1, 2, 5, 14, 42, …), the count of binary trees with `k` inner nodes, so the output itself can be
exponential; with at most 10 operators there are at most 16 796 results.

**Divide and conquer with overlapping sub-problems.** The same sub-expression is reached through many different
choices of outer operators (`3 - 4` inside `2*(3-4)*5` and inside `(2*(3-4))*5`). Memoising the result list per
sub-expression makes each of the O(k²) ranges be computed once: the recursion is an interval DP (problem 87) in
disguise.

**All values must be kept.** For "maximum result" one might hope to keep only the best value of each
sub-expression; with subtraction and multiplication that is wrong (the best total may need the *smallest* right
operand, or two negatives). Here the full list is asked for anyway. When only an optimum is wanted, keep **both
the minimum and the maximum** per range (the lesson of problem 152).

## Approaches

### 1. Recursion: every operator as the last one applied, with memo

**Complexity.** Proportional to the total size of all result lists, O(k · C(k)) for `k` operators.

**Choose it when** asked this question; the code is the definition.

<!-- code: split_at_operator -->

### 2. Bottom-up over ranges of numbers

Tokenise once into numbers and operators, then fill `results[i][j]` for growing range lengths.

**Complexity.** The same; no recursion and no substring keys.

**Choose it when** you want the interval-DP form made explicit, or the tokens are needed anyway.

<!-- code: interval_dp -->

## The general form

See the tables in problems 87 and 95: *solve a range by trying every place to split it.* Expression-shaped
members:

- 241 Different Ways to Add Parentheses (all values).
- 1896 Minimum Cost to Change the Final Value of Expression, 312 Burst Balloons, 1039 Minimum Score
  Triangulation: an optimum over all split trees.
- 282 Expression Add Operators: the operators are unknown and the grouping is the usual precedence.
- 22 Generate Parentheses, 96 Unique BSTs: counting the same family of trees.

## Edge cases

- A lone number, also with several digits (no operator at all).
- Operators that are associative (several groupings give the same value; each is listed).
- Negative intermediate results.

## Related problems

- 95 Unique Binary Search Trees II, 96 Unique Binary Search Trees, 224 Basic Calculator, 312 Burst Balloons.
