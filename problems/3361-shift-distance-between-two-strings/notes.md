## The task

Change `s` into `t` letter by letter. Moving a letter forward costs `nextCost` of the letter you move from; moving backward costs
`previousCost` of the letter you move from (the alphabet wraps around). Return the cheapest total.

## Background

**Each letter on its own:** go all the way forward or all the way back, whichever is cheaper.

**Fast costs.** Write the alphabet twice so wrapping is just "go further". Prefix sums of forward costs and of backward costs give each trip's
cost with one subtraction.

## Approaches

### 1. For each pair of letters, compare going forward (adding nextCost of each letter passed) with going backward (adding previousCost); prefix sums over the alphabet written twice give each cost in O(1)

**Complexity.** O(n + 26).

<!-- code: both_ways -->

## The general form

*Costs along a circle: lay it out twice and use prefix sums.*

- 3361 Shift Distance Between Two Strings.
- 1652 Defuse the Bomb.

## Edge cases

- Equal letters (0).

## Related problems

- 1652.
