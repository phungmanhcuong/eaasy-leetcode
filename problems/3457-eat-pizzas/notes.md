## The task

You eat exactly 4 pizzas a day until all are gone. On odd days (1st, 3rd, …) you gain the weight of the heaviest of the 4; on even days you gain
the second heaviest. Return the most weight you can gain.

## Background

**Odd days are cheap.** An odd day needs only one big pizza (the other three can be the smallest). So give the largest pizzas to the odd days.

**Even days cost two big pizzas.** To gain a pizza as the second heaviest, a heavier one must be eaten the same day. So from what is left, the
best even-day gains are every second pizza: skip one, take one.

The days can be eaten in any order of pizzas, so this order is reachable (the small pizzas fill the rest).

## Approaches

### 1. Sort from big to small; odd days take the largest pizzas outright (one each); each even day then needs two of the remaining big ones and gains the smaller, so take every second one after that

**Complexity.** O(n log n).

<!-- code: biggest_first -->

## The general form

*Greedy with two kinds of rounds: give the cheapest rounds the best items first.*

- 3457 Eat Pizzas!.
- 1561 Maximum Number of Coins You Can Get.

## Edge cases

- One day only.

## Related problems

- 1561.
