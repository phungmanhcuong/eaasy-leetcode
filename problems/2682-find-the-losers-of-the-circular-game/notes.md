## The task

`n` friends sit in a circle. Friend 1 has the ball. On turn `i`, the ball is passed `i · k` places onward. The game ends
when someone gets the ball a second time. Return the friends who never got it.

## Background

**Simulate.** Mark who has had the ball. Each turn moves it `i · k` places (mod `n`). Stop when the ball reaches someone
already marked; it takes at most `n` turns.

## Approaches

### 1. Simulate: on turn i the ball moves i * k places around the circle; stop when someone gets it twice; everyone who never got it loses

**Complexity.** O(n).

<!-- code: pass_the_ball -->

## The general form

*Small circular games: simulate with % n.*

- 2682 Find the Losers of the Circular Game.
- 1823 Find the Winner of the Circular Game.

## Edge cases

- Everyone gets the ball (empty list).

## Related problems

- 1823.
