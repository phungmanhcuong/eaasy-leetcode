## The task

Two memory sticks. At second `i`, a program takes `i` bits from the stick with more free memory (the first one on
ties). When neither has `i` free bits, the program crashes. Return `[crash time, memory1, memory2]`.

## Background

**Just simulate.** The amount taken grows each second, so the total taken after `t` seconds is about `t²/2`. The
loop runs only about `√(2 · total memory)` times (a few tens of thousands at most).

## Approaches

### 1. Simulate second by second: take i bits from the stick with more free memory; stop when neither can give i

**Complexity.** O(√(m1 + m2)).

<!-- code: simulate_leak -->

## The general form

*Simulations with growing steps finish quickly: count the steps, then simulate.*

- 1860 Incremental Memory Leak.
- 1518 Water Bottles.

## Edge cases

- Both sticks empty (crash at second 1).

## Related problems

- 1518.
