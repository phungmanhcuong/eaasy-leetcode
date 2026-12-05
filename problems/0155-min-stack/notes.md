## The task

Design a stack with `push`, `pop`, `top` and `getMin`, all in O(1) time.

## Background

**The minimum of a stack depends only on what is below.** A single "current minimum" variable breaks on `pop`:
when the minimum is removed, the previous minimum is unknown. But a stack changes only at the top, so **the
minimum of the elements from the bottom up to any entry never changes while that entry is on the stack**. Store
that value with the entry, and `getMin` is a look at the top.

This is a general principle for stacks: any quantity that is a function of "everything at or below this entry"
can be cached per entry and stays valid, because nothing below ever changes. (Maximum, sum, gcd, a count of
something: all work the same way. For a *queue* it does not hold, which is why "min queue" needs a monotonic
deque or two stacks.)

Three encodings of the same idea, trading memory for cleverness:

| Encoding | Extra memory | Remark |
|---|---|---|
| pairs (value, min so far) | one number per entry | simplest |
| a second stack of minima | one number per **new** minimum | must push duplicates of the minimum (`<=`) |
| differences to the minimum | none | needs wider integers; the sign of an entry says "I am a new minimum" |

**The duplicate trap of the two-stack version.** If a value equal to the current minimum is not pushed on the
minima stack (`<` instead of `<=`), popping one copy removes the minimum while another copy is still in the
stack.

**The Java trap.** `values.pop() == minima.peek()` on `Deque<Integer>` compares **object references**; it works
for small numbers (cached boxes) and fails for large ones. Unbox one side into an `int`, or use `equals`.

## Approaches

### 1. Each entry stores the value and the minimum so far

**Complexity.** O(1) per operation, O(n) space.

**Choose it when** asked this question: least to get wrong.

<!-- code: pairs -->

### 2. A second stack that holds only the minima

**Complexity.** O(1) per operation; the second stack is short when new minima are rare.

**Choose it when** the entries are large or the interviewer asks to save memory.

<!-- code: two_stacks -->

### 3. One stack of differences to the current minimum

Store `val − min` (the minimum *before* the push). A negative entry marks a new minimum; on pop the previous
minimum is recovered as `min − entry`.

**Complexity.** O(1) per operation; one number per entry and one variable. The differences of two 32-bit values
need 64 bits.

**Choose it when** asked for "no second stack"; a nice example of encoding two facts in one number.

<!-- code: difference_encoding -->

## The general form

*A container with an extra O(1) query about its current contents:*

- 155 Min Stack, 716 Max Stack: a stack with a cached aggregate per entry.
- 232 Implement Queue using Stacks + a min-stack on each: a queue with O(1) amortised minimum.
- 239 Sliding Window Maximum: a monotonic deque (the window is a queue).
- 895 Maximum Frequency Stack, 1381 Design a Stack With Increment Operation: other per-entry or lazy
  bookkeeping on stacks.
- 901 Online Stock Span: a monotonic stack answering a query per push.

## Edge cases

- Several copies of the minimum.
- The minimum popped, then `getMin` again.
- Extreme values (the difference encoding overflows 32 bits).
- A stack that becomes empty and is refilled.

## Related problems

- 716 Max Stack, 239 Sliding Window Maximum, 232 Implement Queue using Stacks, 901 Online Stock Span.
