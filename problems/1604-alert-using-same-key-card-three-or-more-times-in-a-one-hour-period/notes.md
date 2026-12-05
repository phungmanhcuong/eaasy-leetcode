## The task

Workers use key cards; each use has a name and a time (`"HH:MM"`, all in one day). Return, in alphabetical
order, the names of workers who used their card **three or more times within one hour** (60 minutes or less).

## Background

**Group by name and sort the times.** Turn each time into minutes after midnight. After sorting a worker's
times, three uses fit into an hour exactly when some three **neighbouring** uses do: check
`time[i] − time[i − 2] ≤ 60`.

**The day does not wrap.** `"23:50"` and `"00:10"` are almost a whole day apart, not 20 minutes.

## Approaches

### 1. Group the times by name, turn them into minutes and sort; a name gets an alert if some three uses in a row fit within 60 minutes

**Complexity.** O(n log n).

<!-- code: group_and_check -->

## The general form

*"k events within a time window": sort the times, compare each with the one k − 1 places earlier.*

- 1604 Alert Using Same Key-Card Three or More Times in a One Hour Period.
- 539 Minimum Time Difference.

## Edge cases

- Exactly 60 minutes apart (counts).
- Times around midnight (no wrapping).

## Related problems

- 539.
