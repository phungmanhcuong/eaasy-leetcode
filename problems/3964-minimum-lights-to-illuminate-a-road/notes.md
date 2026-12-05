## The task

Some spots on a road have bulbs that light a range around them. A new bulb lights its own spot and its two neighbours. Return the fewest new bulbs that
light every spot.

## Background

**What is already lit.** Each existing bulb lights a range of spots. A difference array (+1 at the start, −1 after the end) marks all ranges in O(n).

**Dark stretches.** A new bulb lights 3 neighbouring spots, so a dark stretch of length `L` needs `⌈L / 3⌉` bulbs. Placing them every 3 spots inside the
stretch achieves this. Different stretches do not help each other, so add them up.

## Approaches

### 1. Mark what the existing bulbs light with a difference array; each dark stretch of length L needs ceil(L / 3) new bulbs, since one new bulb lights 3 neighbouring spots

**Complexity.** O(n).

<!-- code: cover_dark_runs -->

## The general form

*Cover gaps with fixed-width pieces: find the gaps (difference array), then ⌈gap / width⌉ each.*

- 3964 Minimum Lights to Illuminate a Road.
- 1326 Minimum Number of Taps to Open to Water a Garden.

## Edge cases

- Everything already lit (0).

## Related problems

- 1326.
