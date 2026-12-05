## The task

Return the day of the week of a date between 1971 and 2100, as its English name.

## Background

**Weekdays repeat every 7 days.** Fix a reference date whose weekday is known; count the days from it to
the given date; the remainder modulo 7 selects the weekday.

**Counting the days.** 1 January 1971 was a Friday. Add

- 365 or 366 for every full year before the given year,
- the lengths of the full months before the given month (February has 29 days in a leap year),
- `day − 1`.

**Leap years** (see [problem 1154](../1154-day-of-the-year/README.md)): divisible by 4, except centuries
not divisible by 400. In this range only 2100 is the exception.

**Zeller's congruence.** A closed formula for the Gregorian calendar; with January and February treated as
months 13 and 14 of the previous year,

```text
h = (day + ⌊13(m + 1) / 5⌋ + K + ⌊K / 4⌋ + ⌊J / 4⌋ + 5J) mod 7        K = year mod 100, J = ⌊year / 100⌋
h = 0 → Saturday, 1 → Sunday, …, 6 → Friday
```

The term `⌊13(m + 1)/5⌋` encodes the irregular month lengths; shifting the year start to March puts the
leap day at the end of the "year".

**In production** use the standard library (`datetime.date(...).weekday()`, `java.time.LocalDate`); the
exercise is about the arithmetic.

## Approaches

### 1. Count the days since 1 January 1971 (a Friday) and take the remainder modulo 7

**Complexity.** O(number of years) time, O(1) space.

**Choose it when** asked this question.

<!-- code: count_days_from_reference -->

### 2. Zeller's congruence: a closed formula for the weekday

**Complexity.** O(1).

**Choose it when** the formula is known.

<!-- code: zeller_congruence -->

## The general form

See [problem 1154](../1154-day-of-the-year/README.md): calendar arithmetic.

- 1185 Day of the Week.
- 1154 Day of the Year.
- 1360 Number of Days Between Two Dates.
- 2409 Count Days Spent Together.

## Edge cases

- The reference date itself.
- Dates in January and February of leap years.
- 2100 (not a leap year).
- 29 February.

## Related problems

- 1154, 1360.
