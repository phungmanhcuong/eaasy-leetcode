## The task

You face opponents in order. To beat one you need strictly more energy **and** strictly more experience than them.
Beating them costs their energy and adds their experience. Before starting, each hour of training adds 1 energy or 1
experience. Return the fewest hours needed.

## Background

**Energy only goes down.** You must have strictly more than the sum of all opponents' energy at the start, so train the
shortfall once.

**Experience only goes up,** so walk through the opponents. Before each one you cannot beat, train just enough to be one
above them; the extra experience you then win only helps later.

## Approaches

### 1. Energy: you need more than the total of all opponents, so train the shortfall once; experience: walk the opponents in order and, before each one you can't beat, train just enough to be 1 above them

**Complexity.** O(n).

<!-- code: train_as_needed -->

## The general form

*Resources that only go down or only go up: total for the first, top-up as you go for the second.*

- 2383 Minimum Hours of Training to Win a Competition.
- 2126 Destroying Asteroids.

## Edge cases

- No training needed (0).

## Related problems

- 2126.
