## The task

Alice and Bob each stay in a city from an arrival date to a leaving date ("MM-DD", same non-leap year, both days
included). How many days are they both there?

## Background

**Turn dates into day numbers** (day of the year). Then it is the overlap of two intervals: from the later arrival to the
earlier departure, or 0 if that is empty.

## Approaches

### 1. Turn each date into its day of the year; the shared days run from the later arrival to the earlier departure

**Complexity.** O(1).

<!-- code: day_of_year -->

## The general form

*Overlap of two intervals: max of the starts to min of the ends.*

- 2409 Count Days Spent Together.
- 1154 Day of the Year.

## Edge cases

- No overlap (0).

## Related problems

- 1154.
