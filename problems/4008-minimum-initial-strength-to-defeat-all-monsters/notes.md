## The task

You fight monsters in order. A monster is beaten if your strength plus its bonus (from boosts covering its index) is at least its strength; then your
strength drops by the monster's strength (not below 0), but the bonus is not used up. Return the smallest starting strength that beats them all.

## Background

**More is never worse.** Starting stronger leaves you at least as strong after every fight, so the set of starting strengths that win is "everything
from some point up". Binary search finds that point. Starting with the sum of all monsters always wins.

**Bonuses per monster.** Many overlapping ranges: add each boost to a difference array, then take running sums.

## Approaches

### 1. More starting strength never hurts (the strength after each fight can only be higher), so binary-search the smallest one that wins; each test replays the fights with the bonuses from a difference array

**Complexity.** O(n + b + n log S), with `S` the sum of the monsters.

<!-- code: search_strength -->

## The general form

*Smallest starting value that survives a process: binary search when "more" never hurts.*

- 4008 Minimum Initial Strength to Defeat All Monsters.
- 2560 House Robber IV.

## Edge cases

- Boosts big enough that 0 works.

## Related problems

- 1665, 2560.
