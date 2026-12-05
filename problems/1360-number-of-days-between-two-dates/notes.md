## The task

Return the number of days between two dates (`YYYY-MM-DD`, years 1971–2100).

## Background

**Measure both dates from the same starting day.** Count the days from 1 January 1971 to each date (full
years, then full months, then days), and subtract. The order of the two dates does not matter: take the
absolute value.

**The leap-year rule:** divisible by 4, except century years, which must be divisible by 400. So 2000 is a
leap year and 2100 is not. (See [problem 1154](../1154-day-of-the-year/README.md).)

**Related:** 1154 (day of the year), 1185 (day of the week).

## Approaches

### 1. Turn each date into the number of days since 1 January 1971 and subtract

**Complexity.** O(number of years).

<!-- code: days_since_1971 -->

## The general form

See [problem 1154](../1154-day-of-the-year/README.md): calendar arithmetic.

- 1360 Number of Days Between Two Dates.
- 1154 Day of the Year.
- 1185 Day of the Week.

## Edge cases

- The same date (0).
- Dates around 29 February.
- 2100 (not a leap year).

## Related problems

- 1154, 1185.
