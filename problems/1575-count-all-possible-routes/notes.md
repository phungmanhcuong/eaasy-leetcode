## The task

Cities stand at given positions; driving between two cities costs fuel equal to their distance. Starting at
`start` with `fuel`, count the routes that end at `finish` (you may pass through any city, including `start`
and `finish`, any number of times). Answer modulo 10⁹ + 7.

## Background

**What matters at any moment?** Only where you are and how much fuel is left. So count routes by
`(fuel left, city)`:

```text
ways[f][c] = (1 if c is finish: you may stop here)
           + sum over other cities j with cost ≤ f of ways[f − cost][j]
```

**Order of filling.** Every drive costs at least 1 fuel (all positions are different), so `ways[f]` only uses
smaller fuel amounts. Fill `f = 0, 1, 2, …`.

**Size.** 200 fuel × 100 cities × 100 next cities = 2 million steps.

**Related:** 576 (out of boundary paths), 688, 935 (knight dialer): all "count paths with a budget".

## Approaches

### 1. ways[fuel][city] = routes from city to finish using at most this much fuel; fill it for fuel from 0 up, trying every next city

**Complexity.** O(fuel · n²) time, O(fuel · n) space.

<!-- code: dp_fuel_city -->

## The general form

*Count walks with a budget: DP over (budget left, position).*

- 1575 Count All Possible Routes.
- 576 Out of Boundary Paths.
- 935 Knight Dialer.

## Edge cases

- Start equals finish with no fuel (1 route: stay).
- Not enough fuel to reach finish (0).

## Related problems

- 576, 935.
