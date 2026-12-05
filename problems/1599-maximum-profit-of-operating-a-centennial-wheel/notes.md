## The task

A Ferris wheel has gondolas for 4 people. Before rotation `i`, `customers[i]` new people arrive. Each rotation
up to 4 waiting people board (each pays `boardingCost`), and the rotation costs `runningCost`. You can stop at
any time. Return the number of rotations that gives the highest profit (the smallest such number), or −1 if
profit can never be positive.

## Background

**Just simulate.** Keep the number of people waiting and the running profit. After each rotation, if the
profit is higher than ever before, remember this rotation. Keep going while people are still arriving or
waiting.

**"Strictly higher"** keeps the earliest rotation when the best profit is reached more than once. Starting
the best profit at 0 makes the answer −1 when profit never becomes positive.

## Approaches

### 1. Rotate step by step while people are waiting or still arriving; board up to 4 each time, track the profit and remember the rotation where it was highest

**Complexity.** O(n + total customers / 4).

<!-- code: simulate_wheel -->

## The general form

*Step-by-step processes: simulate and remember the best moment.*

- 1599 Maximum Profit of Operating a Centennial Wheel.
- 1518 Water Bottles.

## Edge cases

- No positive profit ever (−1).
- The best profit reached early, then falling.

## Related problems

- 1518.
