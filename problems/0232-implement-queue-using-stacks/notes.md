## The task

Implement a queue (first in, first out) using only stack operations: push to the top, pop from the top, look at
the top, size, is-empty. The follow-up asks for O(1) **amortised** time per operation.

## Background

**Two reversals make a queue.** A stack reverses order: what goes in last comes out first. Pouring one stack
into another reverses the order **again**, so the element that went in first ends up on top. That is the whole
idea:

```text
push 1, 2, 3 into the in-stack:      in = [1, 2, 3]   (3 on top)
pour into the out-stack:             out = [3, 2, 1]  (1 on top)   → pops give 1, 2, 3
```

**Be lazy about pouring.** Elements already in the out-stack are in the right order and older than anything in
the in-stack. So:

- `push`: always onto the in-stack.
- `pop` / `peek`: take from the out-stack; **only when it is empty**, pour the whole in-stack across first.

Pouring while the out-stack still has elements would bury older elements under newer ones and break the order.

**Amortised O(1).** A single `pop` can cost O(n) (a pour). But each element is pushed onto the in-stack once,
moved to the out-stack once, and popped once: at most four stack operations in its lifetime. So any sequence of
`m` queue operations costs O(m) stack operations in total: O(1) per operation **on average over the sequence**,
although not in the worst case of a single call. This is the textbook example of amortised analysis ("each
element pays for its own moves when it is pushed").

Compare with problem 225 (a stack from queues): there no lazy trick exists and one operation stays O(n), because
moving elements through a queue does not reverse them.

**Where it is used.** Two-stack queues appear in functional languages (immutable lists are stacks) and, with a
"minimum so far" stored per stack entry (problem 155), give a queue with O(1) amortised `min`: a way to compute
sliding-window minima.

## Approaches

### 1. An in-stack and an out-stack; transfer only when the out-stack is empty

**Complexity.** O(1) amortised per operation; a single `pop` or `peek` can take O(n).

**Choose it when** asked this question.

<!-- code: two_stacks_lazy -->

### 2. Keep one stack in queue order by reversing on every push

Before each push, lift everything onto a helper stack, put the new element at the bottom, and put everything
back.

**Complexity.** `push` O(n) always; `pop`, `peek`, `empty` O(1) in the worst case.

**Choose it when** pops and peeks must be worst-case O(1) and pushes are rare; otherwise approach 1 is better in
every respect.

<!-- code: reverse_on_push -->

## The general form

See [problem 225](../0225-implement-stack-using-queues/README.md): *build one access discipline out of another.*
Amortised arguments of the same kind ("each element is moved a bounded number of times"):

- 232 Queue using Stacks; dynamic arrays (doubling).
- Monotonic stacks and deques (84, 239, 496): each element is pushed and popped at most once.
- Sliding windows with two pointers (3, 76, 209): each pointer moves forward at most n times.
- Union-find with path compression (200, 547).

## Edge cases

- `peek` and `pop` when the out-stack is empty but the in-stack is not.
- Pushes that arrive while the out-stack still holds older elements.
- A queue that becomes empty and is used again.

## Related problems

- 225 Implement Stack using Queues, 155 Min Stack, 622 Design Circular Queue, 239 Sliding Window Maximum.
