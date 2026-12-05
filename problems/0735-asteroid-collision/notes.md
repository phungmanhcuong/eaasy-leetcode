## The task

Asteroids in a row move at the same speed: positive values to the right, negative to the left; the absolute
value is the size. When two meet, the smaller explodes; equal sizes destroy both. Asteroids moving in the same
direction never meet. Return the state after all collisions.

## Background

**Which pairs can collide.** Only a **right-mover followed by a left-mover** (`… +a, −b …`). The other three
neighbour patterns (`− −`, `+ +`, `− +`) never meet.

**A stack of survivors.** Process the asteroids left to right, keeping the survivors so far in a stack. A new
asteroid can only interact with the **most recent** survivor (the top), and only if the top moves right and the
newcomer moves left. Resolve repeatedly:

| Top vs newcomer (sizes) | Result |
|---|---|
| top smaller | the top explodes (pop); the newcomer continues against the next top |
| equal | both explode (pop; the newcomer is gone) |
| top larger | the newcomer explodes |

If the newcomer survives the loop (the stack is empty, or its top moves left, or the newcomer moves right),
push it.

**Why a stack is right.** Collisions always involve neighbours among the survivors, and each collision removes
the later-added of the relevant right-movers first: last in, first out. Each asteroid is pushed once and
popped at most once: O(n) in total.

**The shape of the final answer:** all left-movers first, then all right-movers (`− − … + +`), since any `+ −`
adjacency would still collide.

**In place.** The stack can live in the prefix of the array itself: a write index `size` never overtakes the
read index, so no extra memory is needed beyond the output: the read/write-pointer technique of 26 and 27
combined with a stack (as in 1047 and 2390).

## Approaches

### 1. Stack of surviving asteroids; a left-mover fights the right-movers on top

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: stack -->

### 2. The same, using the front of the input array as the stack

**Complexity.** O(n) time, O(1) extra space.

**Choose it when** memory matters.

<!-- code: in_place_write_index -->

## The general form

*The newcomer interacts with the most recent survivors until it is stopped or they are gone: a stack.*

- 735 Asteroid Collision (sizes decide).
- 1047 Remove All Adjacent Duplicates In String, 2390 Removing Stars From a String.
- 739 Daily Temperatures, 496 Next Greater Element (pop everything the newcomer dominates).
- 2751 Robot Collisions (the same with health that decreases).
- 853 Car Fleet (survivors merge instead of exploding).

## Edge cases

- Equal sizes (both disappear).
- A large left-mover that destroys several right-movers, or all of them.
- Left-movers at the start and right-movers at the end (never collide).
- A newcomer destroyed after destroying others.

## Related problems

- 2751 Robot Collisions, 1047 Remove All Adjacent Duplicates In String, 853 Car Fleet, 739.
