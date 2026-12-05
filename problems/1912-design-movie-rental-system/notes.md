## The task

Shops rent out movies, each copy at a fixed price. Design:

- `search(movie)`: up to 5 shops with an **unrented** copy, cheapest first (smaller shop on ties);
- `rent(shop, movie)` and `drop(shop, movie)`;
- `report()`: up to 5 **rented** copies as `[shop, movie]`, cheapest first (then smaller shop, then smaller movie).

## Background

**Keep everything sorted the way the questions ask.**

- For each movie, a sorted set of its unrented copies, ordered by `(price, shop)`.
- One sorted set of all rented copies, ordered by `(price, shop, movie)`.

Renting moves a copy from its movie's set to the rented set; dropping moves it back. Searching and reporting read
the first five entries.

**Java** uses `TreeSet` (O(log n) moves). The **Python** version keeps sorted lists with binary search; inserting
into a list costs O(n), which is fine for these limits.

## Approaches

### 1. Keep, for every movie, the unrented copies sorted by (price, shop), and one sorted set of rented copies by (price, shop, movie); each call moves a copy between them or reads the first five

**Complexity.** O(log n) per rent or drop in Java; reading five items per query.

<!-- code: sorted_sets -->

## The general form

*"Top k by a fixed order" with items moving between groups: one sorted set per group.*

- 1912 Design Movie Rental System.
- 2353 Design a Food Rating System.

## Edge cases

- A movie nobody has (empty search).
- Nothing rented (empty report).

## Related problems

- 2353.
