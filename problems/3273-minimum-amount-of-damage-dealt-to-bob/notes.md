## The task

Bob fights `n` enemies. Every second, every living enemy hits Bob for its damage, then Bob hits one enemy for `power`. Return the least total
damage Bob takes before all enemies are dead.

## Background

**Each enemy is a job.** Enemy `i` takes `tᵢ = ceil(healthᵢ / power)` seconds to kill, and hurts Bob for `damageᵢ` every second until it dies.
Focus on one enemy at a time.

**Which order?** Compare two enemies next to each other in the order. Killing `i` first costs `tᵢ · damageⱼ` extra; killing `j` first costs
`tⱼ · damageᵢ` extra. So `i` goes first when `tᵢ · damageⱼ < tⱼ · damageᵢ`. Sort with that comparison (no division needed).

## Approaches

### 1. Enemy i takes t_i = ceil(health / power) seconds to kill and hurts Bob every second until then; kill first the enemies with the best damage per second of time (sort by t_i / damage_i, compared with cross-multiplication), then add up the damage

**Complexity.** O(n log n).

<!-- code: ratio_order -->

## The general form

*Order jobs to minimise "weight × finish time": sort by time / weight (compare by cross-multiplying).*

- 3273 Minimum Amount of Damage Dealt to Bob.
- 1665 Minimum Initial Energy to Finish Tasks.

## Edge cases

- One enemy.

## Related problems

- 1665.
