## The task

Return the node where the cycle of a linked list begins, or null if there is no cycle. The list must not be
modified; the follow-up asks for O(1) extra memory.

## Background

[Problem 141](../0141-linked-list-cycle/README.md) detected a cycle with a slow and a fast pointer. Finding
**where it begins** takes one more idea and a short calculation.

**The picture.** A tail of `t` links leads from the head to the cycle's entrance; the cycle has `c` links.

```text
head --- t links --- entrance --- m links --- meeting point
                         ^_____________ cycle of length c ____________|
```

**Phase 1.** Slow (1 step) and fast (2 steps) meet somewhere in the cycle, `m` links past the entrance. At that
moment slow has walked `s` steps and fast `2s`. Fast has covered the same path plus some whole laps:

```text
2s − s = s = k · c        for some k ≥ 1        (the distance between them is a multiple of the cycle length)
```

and slow is at `s = t + m` (plus possibly whole laps, which do not matter). So `t + m` is a multiple of `c`:

```text
t + m ≡ 0 (mod c)        ⟹        t ≡ −m (mod c)
```

**Phase 2.** In words: *walking `t` more steps from the meeting point completes whole laps back to the entrance*
(the meeting point is `m` past the entrance; `m + t` is a multiple of `c`). And walking `t` steps from the head
also reaches the entrance. So start one pointer at the head and keep one at the meeting point, advance both one
step at a time: they arrive at the entrance **together**, after exactly `t` steps. The first node where they are
equal is the answer.

Neither `t`, `m` nor `c` is ever computed; the equality test does the arithmetic.

**With a set** there is nothing to prove: the first node visited twice is the entrance.

## Approaches

### 1. Floyd: meet inside the cycle, then walk from the head

**Complexity.** O(n) time (phase 1 at most `t + c` steps, phase 2 exactly `t`), O(1) space.

**Choose it when** the follow-up is asked; be ready to give the argument above.

<!-- code: floyd_two_phases -->

### 2. Hash set: the first node seen twice

**Complexity.** O(n) time, O(n) space.

**Choose it when** memory is no concern.

<!-- code: hash_set -->

## The general form

See the table in problem 141. The two-phase method on other "next" functions:

- 287 Find the Duplicate Number: with `i → nums[i]` on values 1 … n in n + 1 cells, the **entrance of the cycle
  is the duplicated value** (two indices point to it). Phase 2 finds it in O(1) memory without modifying the
  array.
- Cycle **length**: after the meeting, keep one pointer still and count the other's steps until it returns.
- Brent's algorithm: a variant with fewer function evaluations, used in number-theoretic cycle finding.

## Edge cases

- No cycle; empty list.
- The cycle begins at the head (`t = 0`: phase 2 ends at once).
- A single node linked to itself.
- A tail much longer than the cycle (fast makes many laps before the meeting).

## Related problems

- 141 Linked List Cycle, 287 Find the Duplicate Number, 202 Happy Number, 160 Intersection of Two Linked Lists.
