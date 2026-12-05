## The task

Cars on a road move left (`L`), right (`R`) or stand still (`S`), all at the same speed. Two cars moving towards each
other collide for 2 points; a moving car hitting a still car scores 1. After a collision the cars stop. Count the total
points.

## Background

**Who escapes?** Cars at the far left moving left meet nothing; cars at the far right moving right meet nothing.

**Everyone else crashes.** Every other moving car eventually hits something and stops, and each moving car adds exactly
1 point (a head-on crash is 2 points for 2 moving cars). So the answer is the number of moving cars between the escapers.

## Approaches

### 1. Cars at the left going left and cars at the right going right escape; every other moving car crashes exactly once and stops, scoring 1 each

**Complexity.** O(n).

<!-- code: trim_and_count -->

## The general form

*Collision puzzles: find who escapes; count what the rest contribute.*

- 2211 Count Collisions on a Road.
- 735 Asteroid Collision.

## Edge cases

- Nobody collides.

## Related problems

- 735.
