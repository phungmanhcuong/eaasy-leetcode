## The task

Each seed takes some days of your work to plant, then some days to grow on its own. You can only plant one seed at a
time (planting can be split across days), but seeds grow at the same time. Return the earliest day when every seed has
bloomed.

## Background

**Planting is the shared resource; growing is not.** All planting takes the same total time in any order. What the
order changes is which seed starts growing last.

**Plant the slowest growers first.** The seed planted last has the least time left to grow, so it should be the one
that grows fastest. Swapping any two neighbours that break this order never makes the result worse (an exchange
argument). The answer is the latest "planting finished + grow time".

## Approaches

### 1. Planting happens one seed at a time but growing happens in parallel, so plant the seeds that grow longest first; the answer is the latest (planting done + grow time)

**Complexity.** O(n log n).

<!-- code: longest_growth_first -->

## The general form

*Jobs with a shared part and a parallel part: do the jobs with the longest parallel part first.*

- 2136 Earliest Possible Day of Full Bloom.
- 1665 Minimum Initial Energy to Finish Tasks.

## Edge cases

- One seed.

## Related problems

- 1665.
