## The task

Flower `i` blooms on day `bloomDay[i]`. A bouquet needs `k` **neighbouring** bloomed flowers, and each flower
can be used once. Return the first day on which `m` bouquets can be made, or −1 if never.

## Background

**If day `d` works, every later day works too** (more flowers have bloomed). So the answer is the first day
where the check says yes: a binary search over days.

**The check for one day.** Walk through the garden, counting the current run of bloomed flowers. Whenever the
run reaches `k`, make a bouquet and start a new run.

**When is it impossible?** Only when there are fewer than `m · k` flowers in total. Use a 64-bit product:
`m · k` can be 10¹⁰.

This is the same "binary search on the answer" as
[problem 1011](../1011-capacity-to-ship-packages-within-d-days/README.md) and 875.

## Approaches

### 1. Binary search the day; on a given day, walk the garden counting bloomed runs of k flowers; check whether m bouquets fit

**Complexity.** O(n · log(max day)) time, O(1) space.

<!-- code: search_the_day -->

## The general form

See [problem 1011](../1011-capacity-to-ship-packages-within-d-days/README.md): binary search on the answer
with a yes/no check.

- 1482 Minimum Number of Days to Make m Bouquets.
- 875 Koko Eating Bananas.
- 1011 Capacity To Ship Packages Within D Days.

## Edge cases

- Too few flowers (−1).
- Exactly enough flowers.
- Very large days.

## Related problems

- 875, 1011.
