## The task

Buy copies of items within a budget. Buying item `i` (at least once) also gives one free copy of every other item whose factor is a multiple of
`factor[i]`. More copies of `i` give no more free items. Return the most copies you can end up with.

## Background

**The first copy is special.** The first copy of item `i` is worth `1 + (number of other items with a factor divisible by factor[i])`. Every further
copy is worth just 1.

**Split the problem.**

- Which items get a first copy is a 0/1 knapsack over the budget (budget and prices are at most 1500).
- Any money left is best spent on the cheapest item, 1 copy per `cheapest` coins. (If that item was not bought yet, buying it is worth even more, and
  the knapsack already considers that.)

Try every amount spent on first copies and add what the rest buys.

**The free counts.** Count items per factor, then for each factor add up the counts at its multiples, like a sieve.

## Approaches

### 1. Buying the first copy of item i is worth 1 plus the number of other items whose factor it divides; more copies are worth 1 each, so extra money is best spent on the cheapest item; run a 0/1 knapsack on the first copies and fill the rest of the budget with the cheapest item

**Complexity.** O(n · budget + F log F).

<!-- code: knapsack_then_cheapest -->

## The general form

*Items whose first unit is worth more than the rest: knapsack on first units, then fill up with the cheapest unit.*

- 3946 Maximum Number of Items From Sale I.
- 3947 Maximum Number of Items From Sale II.

## Edge cases

- Nothing affordable (0).
- Several items with the same factor (each gets the others for free).

## Related problems

- 3947.
