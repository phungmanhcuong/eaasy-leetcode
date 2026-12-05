## The task

Tasks are worked on in order across shifts; an unfinished task continues in the next shift. If a shift finishes the last task, the rest of that shift
is lost and the next shift starts again from task 0. After each shift, return how many tasks are not finished.

## Background

**Progress in the current round.** Keep `done`, the work done since the round started. A shift of length `s`:

- if `done + s` reaches the total time of all tasks, every task is finished: answer 0, and the next round starts from 0;
- otherwise `done` grows by `s`.

**Finished tasks.** Task `k` is finished when the first `k` tasks fit in `done`. With prefix sums, binary search finds how many fit.

## Approaches

### 1. Track how much work of the current round is done; a shift either finishes the round (then everything restarts and 0 tasks are unfinished) or adds its time to the progress; the number of finished tasks is how many prefix sums of the tasks fit in the progress (binary search)

**Complexity.** O(n + q log n).

<!-- code: progress_in_cycle -->

## The general form

*Progress through a list of jobs: prefix sums plus binary search for "how many are done".*

- 4012 Count of Unfinished Tasks After Each Shift.
- 1894 Find the Student that Will Replace the Chalk.

## Edge cases

- A shift that ends exactly on the last task (0, and a new round).
- Times above 2³¹ (use 64-bit sums).

## Related problems

- 1894.
