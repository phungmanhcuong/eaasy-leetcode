## The task

Turn a date like `"20th Oct 2052"` into the form `"2052-10-20"` (year, then two-digit month, then two-digit
day).

## Background

**Split on spaces** into day, month and year.

- Day: remove the last two letters (`st`, `nd`, `rd`, `th`) and pad to two digits.
- Month: look up its number (Jan = 1, …, Dec = 12) and pad to two digits.

## Approaches

### 1. Split into day, month and year; drop the day's two-letter ending; look up the month number; pad with zeros

**Complexity.** O(1).

<!-- code: split_and_map -->

## The general form

*Fixed text formats: split, convert each part, join.*

- 1507 Reformat Date.
- 1154 Day of the Year.

## Edge cases

- One-digit days and months (need a leading zero).

## Related problems

- 1154.
