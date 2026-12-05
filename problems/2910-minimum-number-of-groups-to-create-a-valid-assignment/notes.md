## The task

Put balls into boxes. All balls in a box must have the same number on them, and the box sizes may differ by at most 1. Return
the fewest boxes.

## Background

**Every box holds `k` or `k + 1` balls** for some `k`. Bigger `k` means fewer boxes, so try `k` from large to small. `k` can be at
most the smallest count, since every value needs at least one box.

**Splitting one count `c`.** Use as few boxes as possible: `g = ceil(c / (k + 1))`. That works if each of the `g` boxes can still
get at least `k` balls, that is `g · k ≤ c`. If any count fails, try a smaller `k`.

## Approaches

### 1. Count each value; all boxes hold k or k + 1 balls, and k can be at most the smallest count; try k from there downwards; a count c splits into ceil(c / (k + 1)) boxes if that many boxes can hold at least k each

**Complexity.** O(n + m · d), where `m` is the smallest count and `d` the number of different values.

<!-- code: try_sizes -->

## The general form

*Split counts into near-equal groups: try each group size, largest first.*

- 2910 Minimum Number of Groups to Create a Valid Assignment.
- 914 X of a Kind in a Deck of Cards.

## Edge cases

- One value only (one box).

## Related problems

- 914.
