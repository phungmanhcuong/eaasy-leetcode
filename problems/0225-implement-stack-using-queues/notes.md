## The task

Implement a stack (last in, first out) using only queue operations: add to the back, remove from the front, look
at the front, size, and is-empty. The follow-up asks for a single queue.

## Background

**The mismatch.** A queue hands back the **oldest** element; a stack must hand back the **newest**. In a queue
the newest element is at the back, the one place a queue cannot reach. Something has to move.

**Rotation with one queue.** A queue can cycle its contents: "remove the front, add it at the back" moves one
element from the front to the back without changing the others' order. Doing this `size − 1` times right after
adding a new element brings the new element to the **front**:

```text
queue (front … back):   3 2 1          push 4:   3 2 1 4  →  2 1 4 3  →  1 4 3 2  →  4 3 2 1
```

So the queue is kept in stack order at all times: the front is the top. `push` costs O(n); `pop`, `top` and
`empty` are single queue operations.

**Two queues, the other trade-off.** Keep arrival order (push is a plain add, O(1)). To pop, move all elements
but the last into a second queue; the one left is the newest. Then the queues swap roles. Here `pop` costs O(n).

**There is no free lunch here.** One of push or pop must be O(n) in these designs; which one to pay for depends
on which operation is more frequent. Compare with problem 232 (a queue from two stacks), where the asymmetry
disappears: reversing through a stack *twice* restores queue order, and each element is moved at most twice in
total, giving O(1) **amortised** for every operation. A stack from queues has no such trick, because passing
elements through a queue does not reverse them.

**Honouring the restriction.** Using a deque's `pop()` from the right would be using a stack to build a stack.
The code touches only the queue operations.

## Approaches

### 1. One queue: after each push, rotate the new element to the front

**Complexity.** `push` O(n); `pop`, `top`, `empty` O(1).

**Choose it when** asked this question; it answers the follow-up and keeps the invariant simple.

<!-- code: one_queue_rotate -->

### 2. Two queues: push is O(1), pop moves all but the last element across

**Complexity.** `push` O(1); `pop` and `top` O(n).

**Choose it when** pushes dominate.

<!-- code: two_queues -->

## The general form

*Build one access discipline out of another:*

- 225 Stack using Queues (rotation), 232 Queue using Stacks (two reversals, amortised O(1)).
- 155 Min Stack, 716 Max Stack: a stack with an extra query.
- 622 / 641 Design Circular Queue / Deque: a queue or deque on a fixed array with wrap-around indices.
- 1381 Design a Stack With Increment Operation, 895 Maximum Frequency Stack: stacks with lazy or grouped
  bookkeeping.

## Edge cases

- `empty` on a new stack.
- `top` must not remove the element.
- Pushes after the stack has become empty again.

## Related problems

- 232 Implement Queue using Stacks, 155 Min Stack, 622 Design Circular Queue, 641 Design Circular Deque.
