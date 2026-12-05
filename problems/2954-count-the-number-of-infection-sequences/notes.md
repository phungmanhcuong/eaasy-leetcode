## The task

Children stand in a row; some are sick. Each second, exactly one healthy child next to a sick child gets sick. Count the possible
orders in which the healthy children get sick, modulo 10⁹ + 7.

## Background

**Gaps of healthy children.** The sick children split the healthy ones into gaps. Each gap fills up on its own.

**Inside one gap.**

- A gap at either end of the row can only grow from one side: 1 order.
- A gap between two sick children grows from either side. Each step takes the leftmost or the rightmost healthy child, until the last
  one: `2^(length − 1)` orders.

**Mixing the gaps.** The gaps' steps can be interleaved in any way. The number of ways to mix them is
`(total healthy)! / (g₁! · g₂! · …)`. Multiply that by the orders inside each gap. Division modulo a prime uses the modular inverse.

## Approaches

### 1. The healthy children form gaps between sick ones; mix the gaps' infection orders together (a multinomial coefficient); a gap between two sick children can also grow from both ends, giving 2^(length - 1) orders inside it

**Complexity.** O(n).

<!-- code: multinomial -->

## The general form

*Count orders of independent processes: multinomial coefficient for mixing, times the orders inside each process.*

- 2954 Count the Number of Infection Sequences.
- 1916 Count Ways to Build Rooms in an Ant Colony.

## Edge cases

- Everyone already sick (1).

## Related problems

- 1916.
