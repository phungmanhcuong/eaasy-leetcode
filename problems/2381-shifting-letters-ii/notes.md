## The task

Each shift `[start, end, direction]` moves every letter from `start` to `end` one step forward (`1`) or backward (`0`)
in the alphabet, wrapping around (`z` → `a`). Apply all shifts and return the string.

## Background

**Do not apply each shift letter by letter.** With many long shifts that is too slow.

**A difference array.** For a shift, add +1 (or −1) at `start` and the opposite at `end + 1`. A running sum over the array
then gives each letter's total shift. Take it modulo 26.

## Approaches

### 1. Record each shift as +1 / -1 at its start and the opposite right after its end; a running sum then gives each letter's total shift; apply it mod 26

**Complexity.** O(n + q).

<!-- code: difference_array -->

## The general form

*Many range updates, read once at the end: a difference array.*

- 2381 Shifting Letters II.
- 1109 Corporate Flight Bookings.

## Edge cases

- Shifting backwards past `a`.

## Related problems

- 1109.
