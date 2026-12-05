## The task

Folders are created one by one with the given names. If a name is already used, the system adds a suffix
`(k)` with the smallest `k ≥ 1` that makes it unused. Return the names actually given.

## Background

**Remember, for each name, where to start counting.** Store `next[name]` = the next suffix number worth
trying. When `name` is taken again, start from there and count up until `name(k)` is free. Then save `k + 1`
for next time: all smaller numbers are already taken, so we never check them again.

**Every name given out is itself "taken".** A created name like `a(1)` must also go into the map, because
later someone may ask for `a(1)` and need `a(1)(1)`.

Each suffix number is tried a limited number of times overall, so the total work stays small.

## Approaches

### 1. Map each name to the next suffix number to try; for a taken name, count up from there until name(k) is free, and remember where you stopped

**Complexity.** O(n + total suffix tries), times the name length for building strings.

<!-- code: next_suffix_map -->

## The general form

*Give out the smallest free number per key: remember where the last search stopped.*

- 1487 Making File Names Unique.
- 2671 Frequency Tracker.

## Edge cases

- A name that already looks like `name(k)`.
- Many copies of the same name.

## Related problems

- 2671.
