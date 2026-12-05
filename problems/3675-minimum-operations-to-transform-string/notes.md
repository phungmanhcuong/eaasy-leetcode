## The task

One operation picks a letter and changes all its copies to the next letter (`z` becomes `a`). Return the fewest operations to turn the whole string
into `a`s.

## Background

**The smallest letter decides.** Every letter must travel forward around to `a`. Start with the smallest letter (not `a`): shifting it step by step
catches up with each bigger letter, after which they move together. So the total is the distance from the smallest letter around to `a`:
`26 − (its position)`.

## Approaches

### 1. Shifting the smallest letter (other than 'a') forward carries every bigger letter along when it catches up, so the steps needed are the distance from that smallest letter around to 'a'

**Complexity.** O(n).

<!-- code: smallest_letter_wraps -->

## The general form

*Moves that merge items as they meet: the item farthest from the goal decides the count.*

- 3675 Minimum Operations to Transform String.
- 1758 Minimum Changes To Make Alternating Binary String.

## Edge cases

- All `a` already (0).

## Related problems

- 1758.
