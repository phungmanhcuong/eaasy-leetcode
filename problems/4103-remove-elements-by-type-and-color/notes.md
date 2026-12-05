## The task

Remove exactly `groupSize[t]` neighbouring elements that all have type `t` and the same colour; the rest close the gap. Can every element be removed?

## Background

**Only the (type, colour) pair matters.** Two elements can be removed together only if both match, so think of each element as one "kind".

**The order of removals does not matter.** Elements of one kind are all alike. When a run of one kind is long enough, removing any `g` of them leaves the
same thing, and removals of different kinds never fight over the same elements. So whatever order we choose, what is left at the end is the same.

**A stack.** Push elements as runs of the same kind. When the top run reaches its group size, remove it at once; the run below may now continue.
Everything can be removed exactly when the stack ends empty.

## Approaches

### 1. Treat each element as its (type, colour) pair; push elements on a stack of runs of equal pairs, and remove a run as soon as it reaches its group size; when the stack ends empty, everything can be removed (the order of removals never changes the final result)

**Complexity.** O(n).

<!-- code: stack_of_runs -->

## The general form

*Repeatedly delete k equal neighbours: a stack of runs.*

- 4103 Remove Elements by Type and Color.
- 1209 Remove All Adjacent Duplicates in String II.

## Edge cases

- Same type but different colours (they do not join).

## Related problems

- 1209.
