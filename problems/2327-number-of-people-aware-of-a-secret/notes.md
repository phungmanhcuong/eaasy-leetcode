## The task

On day 1 one person knows a secret. Each person starts telling one new person per day from `delay` days after learning
it, and forgets it `forget` days after learning it (and stops telling on that day). How many people know the secret at
the end of day `n`? (Modulo 10⁹ + 7.)

## Background

**Track how many people learn the secret on each day.** A person who learned on day `s` tells one new person on each day
from `s + delay` to `s + forget − 1`. So the people learning on day `d` are the sum of `learned[s]` for `s` from
`d − forget + 1` to `d − delay`.

**At the end,** the people who still know are those who learned in the last `forget` days.

With `n ≤ 1000`, a simple double loop is enough (prefix sums would make it O(n)).

## Approaches

### 1. new[d] = people who learn the secret on day d: the sum of new[d'] for the days d' whose people are sharing on day d (from d - forget + 1 to d - delay); at the end, add up those who have not forgotten

**Complexity.** O(n · forget).

<!-- code: new_per_day -->

## The general form

*Spreading with delays: count new arrivals per day; each day depends on a window of earlier days.*

- 2327 Number of People Aware of a Secret.
- 2092 Find All People With Secret.

## Edge cases

- `delay = 1`.
- `forget` larger than `n`.

## Related problems

- 2092.
