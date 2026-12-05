## The task

Replace a number by the sum of the squares of its digits, and repeat. The number is *happy* if this process
reaches 1; otherwise it loops for ever without reaching 1. Decide which.

## Background

**An iterated function, again.** The process is `x₀ = n`, `xᵢ₊₁ = f(xᵢ)` with `f` = "sum of squared digits".
This is the setting of problem 141: either the sequence reaches a fixed point (here 1, since `f(1) = 1`) or it
enters a cycle. The same two tools apply: a **set** of values seen, or **Floyd's two pointers**.

**Why it cannot grow without bound.** A number with `d` digits maps to at most `81·d`. For a 10-digit number
that is 810; for a 3-digit number at most 243. So after one step the sequence lives among the numbers below a
few hundred for ever: a finite set, in which an infinite sequence must repeat. That bound is what guarantees
termination and makes the running time essentially constant.

**What the cycle looks like.** There is exactly one cycle besides the fixed point 1:

```text
4 → 16 → 37 → 58 → 89 → 145 → 42 → 20 → 4
```

Every unhappy number falls into it. So "reaches 4" is equivalent to "unhappy", and a version that simply loops
`while n != 1 and n != 4` is correct; it relies on a fact found by exhaustive check rather than on a general
method.

## Approaches

### 1. Follow the sequence, remembering what was seen

**Complexity.** Each step costs O(number of digits); the number of steps before 1 or a repeat is small (under 20
for 32-bit inputs). Memory: the values visited.

**Choose it when** asked this question.

<!-- code: hash_set -->

### 2. Floyd's two pointers on the sequence

Run a slow and a fast copy of the sequence. If the fast one reaches 1, the number is happy; if the two meet at
another value, the sequence is in the cycle.

**Complexity.** The same time bound, O(1) memory.

**Choose it when** constant memory is asked, or to show that cycle detection is not about linked lists.

<!-- code: floyd -->

## The general form

See the table in [problem 141](../0141-linked-list-cycle/README.md): *does iterating a function from a start
value repeat?* Digit-function relatives:

- 258 Add Digits (sum of digits until one digit remains: a closed form, the digital root).
- 1945 Sum of Digits of String After Convert, 2520-style digit loops.
- 263 Ugly Number, 172 Factorial Trailing Zeroes: other problems decided by repeated division.
- 166 Fraction to Recurring Decimal: the repeat is the answer.

## Edge cases

- 1 (already happy).
- Numbers inside the cycle (4, 89).
- The largest 32-bit input (one step brings it below 1000).

## Related problems

- 141 Linked List Cycle, 258 Add Digits, 263 Ugly Number, 287 Find the Duplicate Number.
