## The task

You may delete a letter, insert a letter, or change a letter to the next letter of the alphabet (each costs 1). Make every letter that appears
in the string appear the same number of times. Return the fewest operations.

## Background

**Fix the final count `t`.** Every letter ends with either 0 or `t` copies. Try every `t` from 1 to the largest count.

**Extra copies cost 1 each, either way.** A copy that has to go can be deleted (1) or changed to the next letter (1). Changing it is never worse,
and the changed copy may fill a shortage of the next letter for free (saving an insertion). Moving a copy two letters ahead costs 2, the same
as delete + insert, so only the next letter matters.

**DP over the 26 letters.** Remember whether the previous letter ended with 0 or `t` copies, because that decides how many copies it can pass
on (all of them, or only its extras). A letter that ends with `t` and has fewer copies fills the gap with passed-on copies first, then
insertions.

## Approaches

### 1. Try every final count t; each letter must end with 0 or t copies; extra copies cost 1 each whether deleted or shifted to the next letter, and shifted ones can fill the next letter's shortage for free; a DP over the 26 letters remembers whether the previous letter kept t or 0 (which decides how many it can pass on)

**Complexity.** O(max · 26).

<!-- code: target_and_carry -->

## The general form

*Make all counts equal with moves to a neighbour: fix the target, then DP along the line with "how much can be passed on".*

- 3389 Minimum Operations to Make Character Frequencies Equal.
- 1647 Minimum Deletions to Make Character Frequencies Unique.

## Edge cases

- Already good (0).

## Related problems

- 1647.
