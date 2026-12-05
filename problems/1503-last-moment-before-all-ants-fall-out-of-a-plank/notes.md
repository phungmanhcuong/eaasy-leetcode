## The task

Ants walk on a plank of length `n`, one unit per second, some to the left and some to the right. When two
ants meet, both turn around. An ant falls off when it reaches an end. When does the last ant fall off?

## Background

**Bouncing is the same as passing through.** When two ants meet and turn around, the picture looks exactly
like two ants walking through each other: there is still one ant going left and one going right from that
point. The ants' names swap, but we only care **when** the plank is empty.

So pretend there are no collisions. An ant at `x` going left falls off after `x` seconds; one going right
after `n − x` seconds. The answer is the largest of these.

**The same trick** appears in other "particles bounce" puzzles (2731 movement of robots).

## Approaches

### 1. Two ants bouncing off each other look the same as two ants walking through each other, so each ant simply walks straight off its end

**Complexity.** O(n) time, O(1) space.

<!-- code: ignore_collisions -->

## The general form

*Identical objects that bounce off each other: treat them as passing through.*

- 1503 Last Moment Before All Ants Fall Out of a Plank.
- 2731 Movement of Robots.

## Edge cases

- No ants going one way.
- An ant starting at the end it walks toward (0 seconds).

## Related problems

- 2731.
