## The task

Each order is (customer name, table number, food). Build a table: the header is `"Table"` followed by all food
names in alphabetical order; then one row per table (in increasing table number) with how many of each food
that table ordered.

## Background

**This is a pivot table.** Count orders per (table, food) in a map of maps. Collect the food names. Then print
one row per table.

**Sort table numbers as numbers.** As text, `"10"` would come before `"9"`. Convert to integers before
sorting (see the last test).

## Approaches

### 1. Count orders per (table, food) in maps; sort the food names and the table numbers; print the grid

**Complexity.** O(n + T · F + F log F + T log T) for `T` tables and `F` foods.

<!-- code: count_per_table -->

## The general form

*Turn a list of records into a grid of counts: map of maps, then sorted rows and columns.*

- 1418 Display Table of Food Orders in a Restaurant.
- 1366 Rank Teams by Votes.

## Edge cases

- One table.
- Table numbers with different digit counts.

## Related problems

- 1366.
