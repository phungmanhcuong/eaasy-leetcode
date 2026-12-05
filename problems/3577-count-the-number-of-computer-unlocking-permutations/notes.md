## The task

Computer 0 starts unlocked. Computer `i` can be unlocked by an already unlocked computer `j` with `j < i` and `complexity[j] < complexity[i]`. Count
the orders of unlocking all computers (starting with computer 0), modulo 10⁹ + 7.

## Background

**Computer 0 is the key.** It is unlocked from the start and has a smaller index than everyone. If every other computer is harder than computer 0,
computer 0 can unlock any of them at any time, so every order of the other `n − 1` computers works: `(n − 1)!`.

**Otherwise it is impossible.** The computer with the smallest complexity among the others (if it is not above computer 0's) has no one smaller to
unlock it except possibly computer 0, which is not smaller. So the answer is 0.

## Approaches

### 1. Computer 0 can unlock anything harder than itself, so if every other computer is strictly harder, every order of the other n - 1 computers works: (n - 1)!; otherwise some computer can never be unlocked: 0

**Complexity.** O(n).

<!-- code: first_is_smallest -->

## The general form

*Counting orders: find the item that makes every order valid or none.*

- 3577 Count the Number of Computer Unlocking Permutations.
- 1359 Count All Valid Pickup and Delivery Options.

## Edge cases

- A computer as easy as computer 0 (0).

## Related problems

- 1359.
