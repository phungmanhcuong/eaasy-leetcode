## The task

Cars on a one-lane road drive towards a `target`. Car `i` starts at `position[i]` with `speed[i]`. A car
cannot overtake: on catching up it joins the car ahead and continues at that speed, forming a **fleet**
(catching up exactly at the target counts). Return the number of fleets that arrive.

## Background

**Compare arrival times, not trajectories.** For each car compute the time it would need **if the road were
empty**:

```text
time = (target − position) / speed
```

A car catches the car (or fleet) ahead **iff its free time is less than or equal to the arrival time of that
fleet**: it would get there no later, so somewhere before or at the target it is stuck behind. Otherwise it
never catches up and arrives later, as a fleet of its own.

**Process from the front.** Sort the cars by position, nearest to the target first. Keep the arrival time of
the fleet directly ahead (the largest time seen so far):

- `time > slowest`: a **new fleet**; it becomes the slowest so far;
- `time ≤ slowest`: joins the fleet ahead; nothing changes.

The fleets are exactly the **prefix maxima** of the time sequence in this order. Counting them is one pass
after the sort.

**The stack formulation.** Scanning from the back of the road instead, keep a stack of arrival times; a new
car ahead with a larger-or-equal time **pops** all the faster cars behind it (they merge into it). The stack
size at the end is the answer: a monotonic stack, the same structure as "next greater element".

**Why no simulation is needed.** Merging only ever slows cars down to the pace of a car ahead, so each fleet's
arrival time equals the free time of its leader, the car nearest the target in it. That makes the leaders
independent of everything behind them.

**Precision.** Times are ratios of integers up to 10⁶; doubles compare them reliably here; for exactness
compare `(target − p₁)·s₂` with `(target − p₂)·s₁` in 64-bit integers.

## Approaches

### 1. From the car nearest the target backwards: a car forms a new fleet only if it needs more time than the fleet ahead

**Complexity.** O(n log n) time for the sort.

**Choose it when** asked this question.

<!-- code: sort_and_count_leaders -->

### 2. Left to right over the sorted cars with a stack: a slower car ahead absorbs the faster ones behind it

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** the fleets themselves (or their sizes) are needed.

<!-- code: stack_of_arrival_times -->

## The general form

*Entities that merge when a faster one reaches a slower one ahead: sort by position, compare times.*

- 853 Car Fleet (count the fleets).
- 1776 Car Fleet II (the time of each collision: stack with a convex-hull flavour).
- 735 Asteroid Collision (opposite directions, annihilation).
- 739 Daily Temperatures, 496 Next Greater Element (the monotonic-stack skeleton).
- 2211 Count Collisions on a Road.

## Edge cases

- A faster car too far behind to catch up.
- Catching up exactly at the target (one fleet).
- Equal speeds (never merge).
- A slow car at the front absorbing all the others.

## Related problems

- 1776 Car Fleet II, 735 Asteroid Collision, 739 Daily Temperatures.
