## The task

Tasks must be done in the given order, one per day (you may also take days off). After doing a task of some type, at
least `space` days must pass before that type is done again. Return the day the last task is done.

## Background

**Remember when each type last ran.** Each task goes on the next day, unless its type ran too recently; then it waits until
`last + space + 1`. Days can pass 32 bits.

## Approaches

### 1. Walk the tasks in order; each task runs on the next day, or later if the same type ran less than `space` days ago (remember the last day of each type)

**Complexity.** O(n).

<!-- code: last_day -->

## The general form

*Cooldown rules: remember the last time each kind happened.*

- 2365 Task Scheduler II.
- 621 Task Scheduler.

## Edge cases

- A huge `space` (days above 32 bits).

## Related problems

- 621.
