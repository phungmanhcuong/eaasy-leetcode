## The task

Both arrays are sorted. Return the smallest number they have in common, or −1.

## Background

**Two pointers.** Move forward whichever pointer is at the smaller value. The first time both point at equal values, that
is the smallest common number.

## Approaches

### 1. Both arrays are sorted: move forward the pointer at the smaller value; the first equal pair is the smallest common value

**Complexity.** O(n + m).

<!-- code: walk_both -->

## The general form

*Two sorted lists: walk them together with two pointers.*

- 2540 Minimum Common Value.
- 349 Intersection of Two Arrays.

## Edge cases

- Nothing in common (−1).

## Related problems

- 349.
