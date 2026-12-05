## The task

`n` passengers board a plane with `n` seats. The first passenger has lost the ticket and sits in a random
seat. Every later passenger takes the assigned seat if it is free, otherwise a random free seat. Return the
probability that the **last** passenger gets the own seat.

## Background

**The classic answer: 1/2 (for `n ≥ 2`).**

**Symmetry argument.** At any moment, the only "displaced" person chooses uniformly among the free seats.
The process is decided the first time someone picks **seat 1** (the first passenger's seat) or **seat `n`**
(the last passenger's seat):

- seat 1 is taken → everybody afterwards finds the own seat free: the last passenger succeeds;
- seat `n` is taken → the last passenger fails.

Whenever a random choice is made, seats 1 and `n` are both still free and are **equally likely** to be
picked. Any other choice just passes the problem on to another displaced passenger. So success and failure
have the same probability: 1/2.

**Recurrence (the mechanical route).** Let `f(n)` be the answer. The first passenger picks

- the own seat (probability `1/n`): success;
- seat `n` (probability `1/n`): failure;
- seat `k` for `2 ≤ k ≤ n − 1`: passengers `2 … k − 1` sit normally, and passenger `k` becomes "the
  passenger without a seat" in a plane with `n − k + 1` seats.

```text
f(n) = 1/n · ( 1 + f(2) + f(3) + … + f(n − 1) )          f(1) = 1
```

Computing a few values gives `1/2, 1/2, 1/2, …`; induction confirms it.

**Workflow.** Derive a recurrence, compute small cases, spot the pattern, prove it by an invariant or by
symmetry: the same path as in 1025 (divisor game), 292 (Nim), 808 (soup servings).

## Approaches

### 1. The answer is 1 for a single passenger and 1/2 otherwise

**Complexity.** O(1).

**Choose it when** the symmetry argument has been given.

<!-- code: one_half -->

### 2. Evaluate the recurrence f(n) = (1 + f(2) + ... + f(n - 1)) / n with a running sum

**Complexity.** O(n) time, O(1) space.

**Choose it when** deriving the result.

<!-- code: recurrence -->

## The general form

*Probability puzzles: a recurrence over the first step, then a pattern or a symmetry.*

- 1227 Airplane Seat Assignment Probability.
- 808 Soup Servings, 837 New 21 Game (probability DP).
- 688 Knight Probability in Chessboard.
- 1025 Divisor Game (pattern from a recurrence).

## Edge cases

- `n = 1` (probability 1).
- `n = 2` (a coin flip).

## Related problems

- 837 New 21 Game, 808, 688.
