## The task

Design a stack-like structure: `push(val)` adds a value; `pop()` removes and returns the **most frequent**
value currently stored, and among equally frequent values the one **pushed most recently**.

## Background

**Think of each copy as living on a "frequency level".** When a value is pushed for the `f`-th time, that
particular copy is "the f-th copy" and is placed on a stack belonging to level `f`:

```text
push 5, 7, 5, 7, 4, 5          level 1: 5 7 4
                               level 2: 5 7
                               level 3: 5
```

`pop` takes the top of the **highest non-empty level**. That value has the maximum frequency (it has a copy on
the top level), and among such values it is the most recently pushed (stack order within the level). Removing
it lowers the value's count by one, which is exactly what removing its top-level copy means; the copies on the
lower levels stay where they are.

Two structures suffice: `count[val]` and a list of stacks indexed by frequency. The maximum frequency changes
by at most one per operation (it is simply the number of levels). Everything is **O(1)**.

**Why the lower levels need no update.** After popping the third 5, the value 5 has frequency 2, and it
already sits on level 2 at the position it had when it *became* frequency 2: the correct recency for
tie-breaking at that level.

**The heap alternative.** Push `(frequency at push time, timestamp, value)` into a max-heap ordered by
frequency, then timestamp. The same "one entry per copy" idea makes lazy deletion unnecessary: popping the top
entry removes the right copy. O(log n) per operation.

**Related designs:** 460 LFU Cache (a list per frequency, with eviction of the *least* frequent), 432 All O`one
(a linked list of frequency buckets), 716 Max Stack.

## Approaches

### 1. A count per value and one stack per frequency level; pop from the highest non-empty level

**Complexity.** O(1) per operation, O(n) space.

**Choose it when** asked this question.

<!-- code: stack_per_frequency -->

### 2. Max-heap of (frequency at push time, push time, value)

**Complexity.** O(log n) per operation.

**Choose it when** the ordering rule might change (a comparator is easier to adapt).

<!-- code: max_heap_with_timestamps -->

## The general form

*Buckets indexed by frequency, each keeping its own order:*

- 895 Maximum Frequency Stack (stack per frequency).
- 460 LFU Cache (recency list per frequency).
- 432 All O`one Data Structure (frequency buckets in a linked list).
- 347 Top K Frequent Elements, 451 (bucket sort by frequency).
- 716 Max Stack, 155 Min Stack (stacks with an extra order).

## Edge cases

- All values different (behaves like a plain stack).
- One value pushed many times.
- Ties in frequency (the most recent push wins).
- Pushes interleaved with pops.

## Related problems

- 460 LFU Cache, 432 All O`one Data Structure, 155 Min Stack, 347.
