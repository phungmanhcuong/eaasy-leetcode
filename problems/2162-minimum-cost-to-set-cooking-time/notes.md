## The task

A microwave takes up to 4 digits: the first two are minutes, the last two are seconds (each up to 99). Missing leading
digits count as zeros. Your finger starts on digit `startAt`; moving to another digit costs `moveCost`, pressing costs
`pushCost`. Return the cheapest way to set exactly `targetSeconds`.

## Background

**Only two ways to write a time.** `m` minutes and `s` seconds, or `m − 1` minutes and `s + 60` seconds (seconds may go
up to 99). Any other split is impossible.

**Leading zeros are never worth typing.** Skipping them gives the same time and never costs more. So type the number
`minutes · 100 + seconds` without leading zeros, and price each way.

## Approaches

### 1. A time can be typed as m minutes and s seconds, or as m - 1 minutes and s + 60 seconds; for each way that fits in 4 digits (minutes and seconds at most 99), price the typing and keep the cheaper

**Complexity.** O(1).

<!-- code: two_ways -->

## The general form

*Few ways to write the same value: list them all and price each.*

- 2162 Minimum Cost to Set Cooking Time.
- 1736 Latest Time by Replacing Hidden Digits.

## Edge cases

- Minutes above 99 (only the second way works).
- Seconds would go above 99.

## Related problems

- 1736.
