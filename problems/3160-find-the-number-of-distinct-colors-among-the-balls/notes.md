## The task

Balls are numbered 0 to `limit` (up to 10⁹). Each query paints one ball a colour. After each query, return how many different colours are in
use.

## Background

**Only painted balls matter.** Keep two maps: ball → colour, and colour → number of balls. Repainting moves the ball from its old colour to
the new one. The answer is the number of colours with at least one ball.

## Approaches

### 1. Keep each ball's colour and how many balls have each colour; when a ball is recoloured, its old colour loses one and the new colour gains one; the answer is the number of colours in use

**Complexity.** O(q).

<!-- code: ball_and_colour_counts -->

## The general form

*"How many different values right now?": a count map, removing keys that drop to 0.*

- 3160 Find the Number of Distinct Colors Among the Balls.
- 2671 Frequency Tracker.

## Edge cases

- Repainting a ball the same colour.

## Related problems

- 2671.
