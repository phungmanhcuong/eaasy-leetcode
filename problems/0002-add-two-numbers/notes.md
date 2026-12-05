## The task

Two non-negative integers are stored as linked lists, one digit per node, **lowest digit first**. Return their sum
in the same form.

## Background

This is the addition taught in school: add column by column from the lowest digit, write `sum % 10`, carry
`sum / 10`. The lists are already in the order the method needs (lowest digit first), so one forward walk is enough.

Two general techniques appear here for the first time:

- **Dummy head.** Building a list needs "append to the tail", and the first append is a special case (there is no
  tail yet). A placeholder node in front removes that special case: always append after `tail`, return `dummy.next`.
- **One loop condition for three endings.** The walk ends when both lists are used up *and* no carry is left.
  Writing the condition as `l1 != null || l2 != null || carry != 0` handles different lengths and the final carry
  without any code after the loop.

Why not convert to integers, add, convert back? The lists hold up to 100 digits; that does not fit in 64 bits.
Digit-by-digit work is how arbitrary-precision arithmetic is done.

## Approaches

### 1. One pass with a carry

Walk both lists together. In each step add the two digits (a missing digit counts as 0) and the carry, append the
last digit of the sum, keep the rest as the new carry.

**Why it is correct.** After step `k` the result holds the lowest `k` digits of the true sum and `carry` holds what
overflows into digit `k + 1`. This holds before the first step (nothing written, carry 0) and each step keeps it.
The carry is at most 1 because `9 + 9 + 1 = 19`.

**Complexity.** Time O(max(m, n)). Extra space O(1); the result itself has max(m, n) or max(m, n) + 1 nodes.

**Choose it when** in doubt: it is the standard answer and has no recursion depth limit.

<!-- code: iterative -->

### 2. Recursion with a carry

The sum of two lists is: one node for the current column, followed by the sum of the two tails with the carry
passed along. The empty case is "both lists empty and carry 0".

**Complexity.** Time O(max(m, n)); the call stack is as deep as the result is long.

**Choose it when** the recursive statement reads more clearly to you and the lists are short (here at most 100
nodes). For long lists the loop is safer.

<!-- code: recursive -->

## The general form

*Add two numbers given digit by digit*, in any base and any container:

- **Lowest digit first** (this problem, or strings read from the right as in 67 Add Binary and 415 Add Strings):
  one pass with a carry.
- **Highest digit first** (445 Add Two Numbers II): the columns must be met from the other end, so reverse the
  lists first, or push the digits on two stacks.
- **Base b:** replace 10 with `b`.
- **Multiplication** (43 Multiply Strings): the same carry idea over a grid of digit products.

## Edge cases

- Lists of different lengths.
- A carry that outlives both lists (`5 + 5`, `999 + 1`).
- Both numbers are 0.

## Related problems

- 67 Add Binary, 415 Add Strings: the same loop on strings.
- 445 Add Two Numbers II: highest digit first.
- 21 Merge Two Sorted Lists: the dummy-head technique again.
