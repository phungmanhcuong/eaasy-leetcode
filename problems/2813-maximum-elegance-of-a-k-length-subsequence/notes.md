## The task

Each item has a profit and a category. Choose exactly `k` items. The *elegance* is the total profit plus (the number of
different categories)². Return the largest elegance.

## Background

**Start with the k most profitable items.** That gives the best profit. Now see if more categories can pay off.

**Trading.** To gain a new category, we must drop a chosen item. Only drop an item whose category is **repeated** (dropping
the only item of a category would lose a category again). Drop the cheapest such item, and bring in the most profitable
item of a category we do not have yet.

Each trade adds one category, so make trades one by one, in that order, and keep the best elegance seen. Items come in
sorted order, so the next new-category item is always the best one left.

## Approaches

### 1. Take the k most profitable items; then try swapping the cheapest repeat-category item for the best item of a new category, one at a time, and keep the best score seen

**Complexity.** O(n log n).

<!-- code: swap_duplicates -->

## The general form

*Profit plus a bonus for variety: start with the best profit, then trade the cheapest duplicates for new kinds.*

- 2813 Maximum Elegance of a K-Length Subsequence.
- 1383 Maximum Performance of a Team.

## Edge cases

- All items in one category.

## Related problems

- 1383.
