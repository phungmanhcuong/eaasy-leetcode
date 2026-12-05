## The task

Each card has a number on its front and on its back. Any subset of cards may be flipped. A number is *good* if
it is facing **down** on some card and facing **up** on **no** card. Return the smallest number that can be
made good, or 0.

## Background

**Which numbers can be hidden from all fronts?** For a number `x`, look at every card showing `x` on at least
one side:

- a card with `x` on **both** sides shows `x` face up no matter what: `x` can never be good;
- a card with `x` on exactly one side can be laid with `x` facing down.

So `x` can be made good **iff no card has `x` on both sides** (and `x` appears somewhere, which then puts it
face down on at least one card). The cards do not interfere with each other: laying every card that carries `x`
with `x` down is always possible.

```text
blocked = { fronts[i] : fronts[i] == backs[i] }
answer  = min of all numbers on any side that are not blocked        (0 if there is none)
```

**The method.** The statement describes a process with 2ⁿ configurations; the solution asks, for each
candidate answer, *what could prevent it*, and finds that the only obstacle is local to single cards. Turning
"choose flips to optimise" into "characterise the feasible values" is the reusable step (compare 1007 minimum
domino rotations: only two candidate values need checking).

## Approaches

### 1. A number printed on both sides of one card can never be hidden; the answer is the smallest other number

**Complexity.** O(n) time, O(n) space.

<!-- code: exclude_same_sided_cards -->

## The general form

*Characterise the feasible values instead of searching over configurations:*

- 822 Card Flipping Game (values not on both sides of one card).
- 1007 Minimum Domino Rotations For Equal Row (the value must be the top or bottom of the first domino).
- 2038, 810 (outcomes decided by a simple invariant).
- 41 First Missing Positive (smallest value not present).
- 2154 Keep Multiplying Found Values by Two (membership in a set).

## Edge cases

- Every card has equal sides (answer 0).
- The smallest number is blocked by one card although other cards carry it on one side only.
- A single card with different sides (the smaller side).

## Related problems

- 1007 Minimum Domino Rotations For Equal Row, 41 First Missing Positive.
