## The task

Each discount (a percentage) can go to at most one item, and each item gets at most one discount. Return the smallest possible total price.

## Background

**Savings.** A discount `d` on price `p` saves `p · d / 100`. To save the most, the largest discount should go on the largest price, the second
largest on the second largest, and so on (swapping a mismatched pair never saves more). Every discount saves something, so use as many as possible.

**Exact arithmetic.** Work with 100 × the total in whole numbers and divide at the end.

## Approaches

### 1. A discount of d% saves p * d / 100, so pair the largest discounts with the largest prices (sorted both ways) and subtract the savings from the total

**Complexity.** O(n log n + k log k).

<!-- code: big_discounts_on_big_prices -->

## The general form

*Pair two lists to maximise the sum of products: sort both the same way (rearrangement inequality).*

- 4014 Minimum Total Price After Applying Discounts.
- 2037 Minimum Number of Moves to Seat Everyone.

## Edge cases

- More discounts than items (the smallest discounts go unused).

## Related problems

- 3974.
