## The task

The *clumsy factorial* of `n` writes `n, n − 1, …, 1` and puts the operators `*  /  +  −` between them in
rotation: `10 * 9 / 8 + 7 − 6 * 5 / 4 + 3 − 2 * 1`. Evaluate it with the usual precedence and **floor
division** (the quotients here are of positive numbers).

## Background

**Evaluating an expression with two precedence levels: a stack of terms.** An expression without parentheses
is a sum of signed terms; `*` and `/` operate **inside** a term. Keep the terms on a stack:

```text
*  : top = top * x
/  : top = top / x
+  : push  x
−  : push −x            (the sign belongs to the new term; later * and / apply to it)
```

At the end add the stack up. The same routine is the basic calculator II (227).

**Division detail.** Pushing `−x` makes later terms negative (`−6 * 5 / 4`), so the division must **truncate
toward zero** to agree with "compute `6 * 5 / 4`, then negate". Java's `/` truncates; Python's `//` floors,
so use `int(a / b)` (exact here: the values are small).

**A constant-time pattern.** For `k ≥ 3`: `k (k − 1) / (k − 2) = k + 1` exactly as floor (since
`k(k−1) = (k+1)(k−2) + 2`). The expression then telescopes: after the first block, each group
`+ (k − 3) − (k − 4)(k − 5)/(k − 6)` contributes `(k − 3) − (k − 3) = 0`. What remains depends only on
`n mod 4`:

```text
n mod 4 = 0 → n + 1      1 → n + 2      2 → n + 2      3 → n − 1          (n ≥ 5)
```

with the small cases 1, 2, 6, 7 for `n = 1 … 4`.

## Approaches

### 1. Evaluate left to right keeping a stack of additive terms: * and / act on the top term, + and - push a new one

**Complexity.** O(n) time and space.

**Choose it when** asked this question.

<!-- code: stack_of_terms -->

### 2. The value follows a pattern of period four: n + 1, n + 2, n + 2, n - 1 (with small exceptions)

**Complexity.** O(1).

**Choose it when** the telescoping argument can be given.

<!-- code: closed_form -->

## The general form

*Evaluate infix expressions with precedence: stack of terms.*

- 1006 Clumsy Factorial (operators in a fixed rotation).
- 227 Basic Calculator II (`+ − * /`).
- 224 Basic Calculator (parentheses), 772 Basic Calculator III.
- 150 Evaluate Reverse Polish Notation.
- 282 Expression Add Operators (the "last term" trick inside backtracking).

## Edge cases

- `n ≤ 4` (the expression ends before a full cycle).
- A negative term followed by `*` and `/` (truncation toward zero).
- Large `n` (the pattern keeps values small: no overflow).

## Related problems

- 227 Basic Calculator II, 224 Basic Calculator, 150.
