## The task

A binary string can be changed with two operations, as often as you like: `"00" → "10"` and `"10" → "01"`.
Return the largest binary string you can reach.

## Background

**What the operations do.**

- `"10" → "01"` moves a zero one place to the left (past a one).
- `"00" → "10"` turns the first of two neighbouring zeros into a one.

**Ones in front of the first zero are already as good as possible.** Leave them alone.

**After the first zero,** pull every later zero to the left until all zeros sit together, starting at the
first zero. Then `"00" → "10"` turns all but the **last** of them into ones. So exactly one zero survives, at
position `first zero + number of zeros − 1`. Everything else is a one.

You cannot do better: the operations never remove the last zero, and they never move a zero to the right of
where this zero ends up without wasting ones.

## Approaches

### 1. Ones before the first zero stay; all the zeros can be gathered and turned into ones except one, which ends at position first_zero + zeros - 1

**Complexity.** O(n).

<!-- code: one_zero_left -->

## The general form

*Rewriting rules: work out what final shape they can reach, then build it directly.*

- 1702 Maximum Binary String After Change.
- 1404 Number of Steps to Reduce a Number in Binary Representation to One.

## Edge cases

- No zeros.
- A single zero.

## Related problems

- 1404.
