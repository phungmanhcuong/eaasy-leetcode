## The task

Foods have a cuisine and a rating. Support `changeRating(food, newRating)` and `highestRated(cuisine)`, which returns the
best-rated food of that cuisine (the alphabetically smaller name on a tie).

## Background

**One ordered collection per cuisine,** sorted by (highest rating first, then name).

- Java: a `TreeSet` per cuisine. To change a rating, remove the food **before** changing its rating (the set uses the
  rating to find it), then add it back.
- Python: a heap per cuisine with lazy deletion: push the new rating, and when reading, skip entries whose rating is out
  of date.

## Approaches

### 1. Keep each food's rating and cuisine; per cuisine keep the foods ordered by (highest rating, smallest name); a rating change removes and re-adds the food

**Complexity.** O(log n) per call (amortised for the heaps).

<!-- code: sorted_per_cuisine -->

## The general form

*Best item per group under updates: a sorted set per group, or heaps with lazy deletion.*

- 2353 Design a Food Rating System.
- 2349 Design a Number Container System.

## Edge cases

- A rating that goes down.
- Equal ratings (the smaller name wins).

## Related problems

- 2349.
