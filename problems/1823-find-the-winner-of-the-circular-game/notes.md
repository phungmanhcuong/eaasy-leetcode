## The task

`n` friends stand in a circle. Counting `k` friends clockwise from the current one (including it), the `k`-th
one leaves; counting starts again from the next friend. The last one left wins. Return the winner (numbered
from 1).

## Background

**Simulating with a list** works (O(n · k) or O(n²)).

**The Josephus formula.** After the first friend leaves, the game continues on `n − 1` friends, starting `k`
places further on. So the winner's position shifts by `k`:

```text
win(1) = 0,    win(n) = (win(n − 1) + k) mod n
```

Build it up from 1 friend to `n`.

## Approaches

### 1. With one friend the winner is position 0; adding friends one at a time, the winner shifts by k each time: win(n) = (win(n - 1) + k) mod n

**Complexity.** O(n) time, O(1) space.

<!-- code: josephus -->

## The general form

*Repeated elimination in a circle: the Josephus recurrence.*

- 1823 Find the Winner of the Circular Game.
- 390 Elimination Game.

## Edge cases

- One friend.
- `k = 1` (the last friend wins).

## Related problems

- 390.
