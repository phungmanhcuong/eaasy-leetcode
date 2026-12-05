## The task

How many structurally different binary search trees can store the keys 1 … n?

## Background

**Count by the root.** If the root is the key `r`, the `r − 1` smaller keys form the left subtree and the `n − r`
larger keys the right subtree. The two subtrees are chosen independently, so the number of trees with root `r` is
a product, and the total is a sum over roots:

```text
count(n) = Σ  count(r − 1) · count(n − r)       for r = 1 … n,      count(0) = 1
```

**Only the number of keys matters, not which keys.** The trees over `{4, 5, 6}` have the same shapes as the
trees over `{1, 2, 3}`. That observation shrinks the state from a range `(lo, hi)` (problem 95) to a single
number, the size: a common simplification when *counting* instead of *listing*.

**The Catalan numbers.** This recurrence defines 1, 1, 2, 5, 14, 42, 132, … with the closed form

```text
C(n) = (2n choose n) / (n + 1),        C(n + 1) = C(n) · 2(2n + 1) / (n + 2)
```

They count every structure that splits as "one element, then two independent sub-structures": binary trees with
n nodes, balanced bracket strings with n pairs (22), triangulations of a polygon, mountain paths that never go
below the start. Recognising the recurrence saves deriving it again.

## Approaches

### 1. Count by root: the Catalan recurrence

**Complexity.** Time O(n²), space O(n).

**Choose it when** asked this question: it can be derived on the spot.

<!-- code: dp -->

### 2. Closed form with a running product

**Complexity.** O(n) multiplications. The intermediate product needs 64 bits (C(19) · 2 · 37 exceeds 2³¹).

**Choose it when** `n` is large or the formula is known. Multiply before dividing; the quotient is always an
integer.

<!-- code: formula -->

## The general form

See the table in [problem 95](../0095-unique-binary-search-trees-ii/README.md). Counting versions of
"root splits into two independent parts":

- 96 Unique Binary Search Trees, 22 (count only): Catalan.
- 1259 Handshakes That Don't Cross: Catalan modulo a prime.
- 823 Binary Trees With Factors: the same product rule with a condition on the root.
- 241 Different Ways to Add Parentheses: the number of results is Catalan(number of operators).

## Edge cases

- n = 1.
- n = 19: 1 767 263 190, just inside the 32-bit range; intermediate values are not.

## Related problems

- 95 Unique Binary Search Trees II, 22 Generate Parentheses, 62 Unique Paths, 1259 Handshakes That Don't Cross.
