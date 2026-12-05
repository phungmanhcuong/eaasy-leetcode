## The task

Write `target` as `x op x op x …` using `+ − * /` with the usual precedence and no parentheses, with the
**fewest operators**. Return that number.

## Background

**What expressions look like.** Without parentheses, an expression is a signed sum of **terms**, each a
product / quotient of `x`'s. Useful terms are powers of `x`:

| Term | Written as | Operators inside the term |
|---|---|---|
| `x⁰ = 1` | `x / x` | 1 |
| `x¹` | `x` | 0 |
| `xᵏ` | `x * x * … * x` | k − 1 |

Each term also needs a **sign** in front (`+` or `−`), except the first term of the whole expression. Count
one sign per term and subtract 1 at the end:

```text
cost(k) = k   for k ≥ 1          cost(0) = 2
```

**The problem becomes:** write `target = Σ cₖ · xᵏ` with integer coefficients (possibly negative) minimising
`Σ |cₖ| · cost(k)`.

**Digits of `target` in base `x`, with a choice per digit.** For digit `d` at power `k`:

- **round down**: use `d` copies of `+xᵏ`; or
- **round up**: use `x − d` copies of `−xᵏ` and add one unit to the next power (a carry).

Processing from the lowest digit with two states, *no carry pending* (`pos`) and *carry pending* (`neg`):

```text
pos' = min( d·k + pos,        (d + 1)·k + neg )           the digit plus an incoming carry, paid directly
neg' = min( (x − d)·k + pos,  (x − d − 1)·k + neg )       overshoot at this power
```

At the end, a pending carry costs one more term `x^k`: `answer = min(pos, k + neg) − 1`.

**Why only powers of x and only these two choices.** Using more than `x` copies of one power is never better
than using the next power; so each coefficient is either the digit (possibly +1 from a carry) or its
complement.

**The same "digit or complement with carry" DP** solves minimal-weight signed representations: 2571 (minimum
operations to reduce an integer to 0 with ± powers of two), 991-style greedy, non-adjacent forms.

## Approaches

### 1. Process the base-x digits from the lowest: each digit is paid directly or by overshooting and borrowing from the next power

**Complexity.** O(log_x target) time, O(1) space.

**Choose it when** asked this question.

<!-- code: digit_dp_two_states -->

### 2. Memoised recursion on (power index, remaining quotient) with the same two choices

**Complexity.** O(log_x target) states (the quotient at each power takes two values).

**Choose it when** the recursive statement is easier to defend.

<!-- code: memo_recursion -->

## The general form

*Cheapest signed representation in a positional system: per digit "pay it" or "pay the complement and
carry".*

- 964 Least Operators to Express Number (base x, cost grows with the power).
- 2571 Minimum Operations to Reduce an Integer to 0 (base 2, unit costs).
- 991 Broken Calculator, 397 Integer Replacement (halve; fix the low bit up or down).
- 1553 Minimum Number of Days to Eat N Oranges.
- 650 2 Keys Keyboard.

## Edge cases

- `target = x` (0 operators) and `target = 1` (`x / x`: 1 operator).
- `target < x` (units cost 2 each: sometimes `x − …` is cheaper).
- Targets just below a power of `x`.
- Exact powers of `x`.

## Related problems

- 2571, 397 Integer Replacement, 991 Broken Calculator.
