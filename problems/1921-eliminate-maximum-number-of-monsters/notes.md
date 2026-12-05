## The task

Monsters walk toward the city. Your weapon kills one monster per minute, starting at minute 0. You lose when a
monster reaches the city. Return how many monsters you can kill.

## Background

**Shoot the monster that arrives first.** Work out each monster's arrival minute (`dist / speed`, rounded up) and
sort. The weapon fires at minutes 0, 1, 2, … So the `i`-th monster in that order is killed in time only if it
arrives **after** minute `i`. The first one that does not is where you lose.

## Approaches

### 1. Work out the minute each monster arrives (round up); sort; the weapon fires at minutes 0, 1, 2, ... so the i-th monster is safe only if it arrives after minute i

**Complexity.** O(n log n).

<!-- code: arrival_order -->

## The general form

*One job per time unit with deadlines: sort by deadline and check each in turn.*

- 1921 Eliminate Maximum Number of Monsters.
- 1705 Maximum Number of Eaten Apples.

## Edge cases

- A monster arriving at the same minute the weapon is ready (too late).

## Related problems

- 1705.
