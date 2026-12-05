## The task

Given two permutations of the same distinct values, decide whether `popped` can be the order of pops of a
stack onto which the values are pushed in the order `pushed` (pops may happen at any time).

## Background

**Simulate, popping greedily.** Push the values one by one. After each push, while the top of the stack is
the next value required by `popped`, pop it.

```text
for v in pushed:  push v;  while top == popped[next]: pop; next += 1
valid  ⇔  the stack is empty at the end
```

**Why popping immediately is right.** Values are distinct. When the top equals the next required value, that
value must be popped before anything else is popped, and pushing more first would bury it under values that
would have to be popped earlier than it. Delaying can only hurt, so the greedy choice is forced: the
simulation follows the *only* possible schedule.

**Cost.** Each value is pushed once and popped at most once: O(n).

**O(1) extra space.** The prefix of `pushed` already consumed can store the stack itself (the write index
never passes the read index): the same trick as in-place stack simulations for strings (1047, 844).

**Background fact.** The pop orders obtainable from pushing `1 … n` are exactly the **231-avoiding**
permutations... equivalently those with no `i < j < k` with `popped` containing the pattern "largest,
smallest, middle" of three pushed positions (`3 1 2` in the test cases); there are Catalan(n) of them.

## Approaches

### 1. Push the values in order; after each push pop while the top equals the next value to be popped

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: simulate_stack -->

### 2. The same simulation using the pushed array itself as the stack

**Complexity.** O(n) time, O(1) extra space (the solution copies the input to leave it unchanged).

<!-- code: simulate_in_place -->

## The general form

*Is a sequence producible by a stack: simulate with forced moves.*

- 946 Validate Stack Sequences.
- 1441 Build an Array With Stack Operations.
- 735 Asteroid Collision, 1047 Remove All Adjacent Duplicates (stack simulations).
- 331 Verify Preorder Serialization of a Binary Tree, 255 Verify Preorder Sequence in BST.
- 2390 Removing Stars From a String.

## Edge cases

- Pop each value right after pushing it.
- Pop everything at the end (reverse order).
- An order that needs a buried value (`3 1 2`).
- A single value.

## Related problems

- 1441, 255, 331, 20 Valid Parentheses.
