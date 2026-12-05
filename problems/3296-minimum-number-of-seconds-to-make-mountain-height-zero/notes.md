## The task

Workers lower a mountain together. For worker `i`, removing the 1st unit takes `t` seconds, the 2nd takes `2t`, the 3rd `3t`, and so on. They
work at the same time. Return the fewest seconds to remove the whole mountain.

## Background

**Binary search the time.** More time never hurts.

**How much can one worker do in time `T`?** Removing `x` units takes `t · (1 + 2 + … + x) = t · x(x + 1)/2` seconds. The largest `x` with
`x(x + 1)/2 ≤ T / t` comes from a square root. Add this up over all workers and compare with the height.

## Approaches

### 1. Binary search the time T; a worker with time t can remove x units if t * (1 + 2 + ... + x) <= T, so x comes from a square root; T is enough if all workers together remove the whole mountain

**Complexity.** O(w · log(answer)).

<!-- code: search_seconds -->

## The general form

*Many workers in parallel with growing costs: binary search the time, count what each worker can do in it.*

- 3296 Minimum Number of Seconds to Make Mountain Height Zero.
- 2594 Minimum Time to Repair Cars.

## Edge cases

- One worker.

## Related problems

- 2594.
