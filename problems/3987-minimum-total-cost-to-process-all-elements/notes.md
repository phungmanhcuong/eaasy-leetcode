## The task

You start with `k` units of a resource. Each number uses that many units. When you are short, you may add `k` units; the 1st addition costs 1, the 2nd
costs 2, and so on. Return the total cost modulo 10⁹ + 7.

## Background

**The number of additions is fixed.** Additions are only allowed when short, and each adds exactly `k`. So before each number, add just enough:
`⌈(x − have) / k⌉`. Nothing smarter is possible.

**The cost.** With `T` additions in total, the cost is `1 + 2 + … + T = T(T + 1)/2`. `T` can be about 10¹⁴, so compute it modulo 10⁹ + 7 (in Java,
divide by 2 with the modular inverse of 2).

## Approaches

### 1. Refills are only allowed when short, and each one adds k, so the number of refills is fixed: before each number, add just enough refills (ceil of the shortfall / k); with T refills in total the cost is 1 + 2 + ... + T = T(T + 1)/2 mod 10^9 + 7

**Complexity.** O(n).

<!-- code: count_refills -->

## The general form

*Growing costs per use: count the uses, then sum the arithmetic series.*

- 3987 Minimum Total Cost to Process All Elements.
- 2491 Divide Players Into Teams of Equal Skill.

## Edge cases

- No refill needed (0).
- A huge number of refills (use 64-bit counts and the modulo at the end).

## Related problems

- 1798.
