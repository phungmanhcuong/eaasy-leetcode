## The task

Return every well-formed string made of `n` pairs of parentheses, in any order.

## Background

**Backtracking with pruning.** Problem 17 enumerated a decision tree in which every path was valid. Here most of
the 2²ⁿ strings of brackets are invalid, and the skill is to **never build an invalid prefix**. A prefix can still
be completed to a valid string exactly when

```text
open  <= n          (not more openers than pairs)
close <= open       (never close what is not open)
```

So at each position the allowed choices are: `(` if `open < n`, and `)` if `close < open`. Every leaf reached
under these rules is valid, so no time is spent on dead ends. Compare with "generate all 2²ⁿ strings and test each
with problem 20": for n = 8 that is 65 536 candidates for 1 430 answers.

**Counting: the Catalan numbers.** The number of answers is Cₙ = (2n choose n) / (n + 1): 1, 2, 5, 14, 42, 132,
429, 1430 for n = 1…8. It grows like 4ⁿ / (n·√n). The same numbers count binary trees with n nodes, ways to
triangulate a polygon, and monotone lattice paths below the diagonal; these objects all share one recursive
structure, shown in approach 2.

## Approaches

### 1. Backtracking with open/close counts

Fill a buffer position by position under the two rules.

**Why every valid string is produced exactly once.** A valid string satisfies both rules at every prefix, so the
path that spells it is never cut off; and different paths spell different strings.

**Complexity.** Cₙ leaves, each copied in O(n): O(4ⁿ / √n). Extra space O(n).

**Choose it when** asked this question.

> [!NOTE]
> The Java version writes into a fixed `char[]` at index `pos`; overwriting the slot replaces the explicit "undo"
> step. The Python version uses a list with append/pop, the textbook form.

<!-- code: backtracking -->

### 2. Split at the partner of the first bracket

A non-empty valid string starts with `(`. Find its matching `)`: the string is `( A ) B`, where `A` and `B` are
valid strings with `k − 1` pairs between them. This split is unique, so

```text
strings(k) = { "(" + a + ")" + b : a in strings(i), b in strings(k − 1 − i), i = 0 … k − 1 }
```

Build `strings(0), strings(1), …, strings(n)` in order. Counting both sides gives the Catalan recurrence
Cₖ = Σ Cᵢ · Cₖ₋₁₋ᵢ.

**Complexity.** The same order of time; it stores the lists for all smaller sizes.

**Choose it when** you want to show the structure, or when the same split is the real subject: 95/96 Unique
Binary Search Trees and 241 Different Ways to Add Parentheses are this recurrence with other objects.

<!-- code: by_first_pair -->

## The general form

*Enumerate only the valid objects, by keeping a small state that says which next choices can still succeed.* The
state here is two counters; elsewhere it is:

- **Permutations (46):** the set of used elements.
- **Combination Sum (39):** the remaining target and the smallest index allowed.
- **N-Queens (51):** the attacked columns and diagonals.
- **Valid IP addresses (93), palindrome partitions (131):** the position in the string and the parts so far.

With several bracket types the counters are not enough; a stack of open types is the state (see problem 20).

## Edge cases

- n = 1.
- The count must match the Catalan number (14 for n = 4, 1430 for n = 8); a missing or doubled string shows up
  there.

## Related problems

- 20 Valid Parentheses, 17 Letter Combinations of a Phone Number, 96 Unique Binary Search Trees,
  241 Different Ways to Add Parentheses, 301 Remove Invalid Parentheses.
