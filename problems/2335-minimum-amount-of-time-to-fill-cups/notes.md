## The task

Each second you fill either 2 cups of **different** kinds, or 1 cup of any kind. Given how many cups of each of 3 kinds
are needed, return the fewest seconds.

## Background

**Two limits.** At most 2 cups per second, so at least `⌈total / 2⌉` seconds. And the largest kind gets at most one cup
per second, so at least `max` seconds.

**The larger limit can always be reached.** If one kind is more than the other two together, pair it with the others
every second and finish it alone: `max` seconds. Otherwise, always fill the two largest kinds; they stay balanced and
finish in `⌈total / 2⌉` seconds.

## Approaches

### 1. Each second fills at most 2 cups and never 2 of the same kind, so you need at least ceil(total / 2) seconds and at least as many as the largest kind; that bound can always be reached

**Complexity.** O(1).

<!-- code: max_or_half -->

## The general form

*Pairing different items: the answer is max(largest group, half the total, rounded up).*

- 2335 Minimum Amount of Time to Fill Cups.
- 1753 Maximum Score From Removing Stones.

## Edge cases

- Only one kind needed.

## Related problems

- 1753.
