## The task

Students take turns in a circle using `chalk[i]` pieces each. Starting with `k` pieces, which student is the first
who cannot get enough?

## Background

**Skip the full rounds.** A full round uses the total of `chalk`, so only `k mod total` matters. Then walk through the
students once.

## Approaches

### 1. Whole rounds use the total chalk, so keep only k mod total; then walk the students until one cannot get enough

**Complexity.** O(n).

<!-- code: mod_then_scan -->

## The general form

*Repeating cycles: remove the full cycles with modulo, then simulate the rest.*

- 1894 Find the Student that Will Replace the Chalk.
- 1560 Most Visited Sector in a Circular Track.

## Edge cases

- `k` an exact multiple of the total (student 0).

## Related problems

- 1560.
