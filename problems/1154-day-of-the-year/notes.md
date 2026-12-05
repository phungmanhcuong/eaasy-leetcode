## The task

Given a date `YYYY-MM-DD` of the Gregorian calendar, return its day number within the year (1 to 366).

## Background

**Day of year = full months before + day of month.** Keep the month lengths in a table and add the first
`month − 1` entries.

**The leap-year rule (Gregorian).** A year is a leap year if it is divisible by 4, **except** century years,
which must be divisible by 400:

```text
leap = (year % 4 == 0) and (year % 100 != 0 or year % 400 == 0)
```

2000 and 2016 are leap years; 1900 and 2019 are not. In a leap year February has 29 days.

**Parsing.** The format is fixed: characters 0-3, 5-6, 8-9, or split at `-`.

**Date problems reuse the same two ingredients** (month table and leap rule): 1185 (day of the week: count
days from a known reference date), 1360 (number of days between two dates: day numbers since an epoch),
1118.

## Approaches

### 1. Add the lengths of the months before the given one (February has 29 days in a leap year) and the day

**Complexity.** O(1).

<!-- code: sum_of_months -->

## The general form

*Calendar arithmetic: month-length table + leap-year rule + days since a reference.*

- 1154 Day of the Year.
- 1185 Day of the Week.
- 1360 Number of Days Between Two Dates.
- 2409 Count Days Spent Together.

## Edge cases

- January (no months before).
- 29 February and 1 March in leap and common years.
- Century years (1900 is not a leap year, 2000 is).
- 31 December (365 or 366).

## Related problems

- 1185 Day of the Week, 1360.
