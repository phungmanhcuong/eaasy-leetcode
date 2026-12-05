## The task

You drive along roads one after another at a fixed speed. After each road (except the last) you must rest until
the next whole hour, unless you **skip** that rest. Return the fewest skips to arrive within `hoursBefore` hours,
or −1.

## Background

**DP over (roads done, skips used).** Keep, for each number of skips, the earliest possible arrival time. For the
next road, either rest (round the time up to a whole hour) or skip (no rounding, one more skip).

**Avoid fractions.** Times like `7/2 hours` cause rounding errors with floating point. Measure time in units of
`1/speed` hours instead: driving a road adds `dist` units, and "a whole hour" means a multiple of `speed`.
Everything stays an integer.

**The answer** is the smallest `j` with an arrival time within `hoursBefore · speed` units.

## Approaches

### 1. Measure time in units of 1/speed hours so everything stays whole; dp[j] = earliest arrival after the roads so far using j skips; a road either waits for the next whole hour or skips the wait

**Complexity.** O(n²) time, O(n) space.

<!-- code: dp_skips_scaled -->

## The general form

*DP over (steps done, special moves used); scale units to avoid floating-point rounding.*

- 1883 Minimum Skips to Arrive at Meeting On Time.
- 1870 Minimum Speed to Arrive on Time.

## Edge cases

- Impossible even with every skip (−1).
- No rests needed.

## Related problems

- 1870.
