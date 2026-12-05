## The task

You start in room 0 on day 0. Each day, if you have visited the current room an **odd** number of times (counting
today), you go to `nextVisit[i]` (which is at most `i`); if **even**, you go to room `i + 1`. On which day do you
first reach the last room? (Modulo 10⁹ + 7.)

## Background

**When you first reach room `i`, every room before it has been visited an even number of times** (otherwise you
would not have moved on). So the past "resets".

**To get past room `i`:** the first visit sends you back to `nextVisit[i]`; from there, walking up to room `i` again
takes exactly as long as it took the first time, `day[i] − day[nextVisit[i]]` days; then the second visit moves you
on. Counting the two moves:

```text
day[i + 1] = day[i] + 1 + (day[i] − day[nextVisit[i]]) + 1
```

## Approaches

### 1. To move past room i you visit it twice; between the visits you go back to nextVisit[i] and walk up again, which takes day[i] - day[nextVisit[i]] days; day[i+1] = 2 * day[i] - day[nextVisit[i]] + 2

**Complexity.** O(n).

<!-- code: first_visit_dp -->

## The general form

*Processes that loop back: find what repeats exactly and write a recurrence.*

- 1997 First Day Where You Have Been in All the Rooms.
- 1823 Find the Winner of the Circular Game.

## Edge cases

- `nextVisit[i] = i` (go straight back to the same room).

## Related problems

- 1823.
