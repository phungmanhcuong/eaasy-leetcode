## The task

Cars come in order; each is allowed to start when the previous car starts. It picks one of two dispensers that still has enough fuel, waits until that
dispenser is free, and then fuels for `demand[i]` seconds. The process stops at the first car that no dispenser can serve. Among the choices that
serve the most cars, return the smallest possible longest wait (or −1 if no car can be served).

## Background

**What a moment looks like.** When car `i` becomes allowed, what matters is: the fuel left in each dispenser, and how much longer each one is busy
(measured from now). The fuel used so far is the sum of the earlier demands, so dispenser 1's fuel follows from dispenser 0's. Busy times are at most
20 seconds. So the states are small: about 50 · 51 · 21 · 21.

**One choice per car.** Choosing dispenser `j` makes the car wait `busy_j`; then "now" moves forward by that wait. Dispenser `j` becomes busy for
`demand[i]`, and the other one's busy time shrinks by the wait. Search both choices with memoisation. Compare results by more cars first, then by a
smaller longest wait.

## Approaches

### 1. Describe the moment a car becomes allowed by (car index, fuel left in dispenser 0, how long each dispenser is still busy); the other dispenser's fuel follows from the total used; search both choices with memoisation, preferring more served cars, then a smaller worst wait

**Complexity.** O(n · F · 21²) states with two choices each.

<!-- code: small_state_search -->

## The general form

*Small scheduling puzzles: find a compact state (here relative busy times), then memoised search.*

- 4009 Minimum Possible Maximum Waiting Time.
- 1235 Maximum Profit in Job Scheduling.

## Edge cases

- The first car cannot be served (−1).
- Serving more cars beats a smaller wait.

## Related problems

- 1882.
