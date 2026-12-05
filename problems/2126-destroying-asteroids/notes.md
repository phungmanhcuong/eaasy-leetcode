## The task

A planet with some mass meets asteroids in any order you choose. If its mass is at least the asteroid's, it destroys it
and gains its mass; otherwise the planet is destroyed. Can it destroy all of them?

## Background

**Take the smallest ones first.** The planet only gets heavier. If it cannot beat the smallest asteroid left, it cannot
beat any other one either. The mass can pass 32 bits.

## Approaches

### 1. Hit the asteroids from smallest to largest; the planet only grows, so if it cannot beat the next smallest one it cannot beat any later one

**Complexity.** O(n log n).

<!-- code: smallest_first -->

## The general form

*Growing strength: face the easiest challenges first.*

- 2126 Destroying Asteroids.
- 502 IPO.

## Edge cases

- The mass passing 32 bits.

## Related problems

- 502.
