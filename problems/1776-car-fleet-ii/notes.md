## The task

Cars drive in one direction on a road, each at its own speed. When a car catches the car in front, they become
one fleet and drive at the slower car's speed. For each car, return the time it first catches the car ahead,
or −1 if never.

## Background

**Look at the cars from the front backwards.** A car's future only depends on the cars in front of it.

**Which car will we hit?** Keep a stack of the cars in front that we might still reach (the nearest on top).
For the top car `j`:

- If we are **not faster** than `j`, we could only reach it after `j` slows down by merging with someone further
  ahead. Then it is that someone we really catch up with, so drop `j` and look further.
- If we would reach `j` only **after** `j` has already merged with the car ahead of it (our time > `j`'s
  collision time), `j` has slowed down by then; drop it and look further.
- Otherwise we hit `j` at time `(position gap) / (speed difference)`.

Each car is pushed and popped once: O(n).

**Related:** 853 (car fleet), 735 (asteroid collision), 2211.

## Approaches

### 1. Go from the last car backwards with a stack of cars ahead; drop a car ahead if we are not faster, or if it merges with another car before we could reach it; the top left is the car we hit

**Complexity.** O(n) time and space.

<!-- code: stack_from_the_right -->

## The general form

*Collisions along a line: process from the front, keep a stack of the cars that can still matter.*

- 1776 Car Fleet II.
- 853 Car Fleet.
- 735 Asteroid Collision.

## Edge cases

- One car (−1).
- Catching a car only after it has merged with another.

## Related problems

- 853, 735.
