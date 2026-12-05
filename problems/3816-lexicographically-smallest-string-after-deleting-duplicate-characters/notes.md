## The task

You may delete one copy of any letter that still appears at least twice, as often as you like. Return the smallest string (dictionary order) you can
end with.

## Background

**Every letter must survive at least once.** So the answer is a subsequence of `s` that keeps at least one copy of each letter; we want the smallest.

**Monotonic stack.** Read the letters left to right. Before keeping a letter, remove bigger letters from the end of the answer, as long as each removed
letter still has another copy (kept earlier, or still to come). Smaller letters earlier make the string smaller.

**The end.** A string is bigger than its own prefix, so at the end, drop letters from the end while they still have another copy in the answer.

## Approaches

### 1. Build the answer on a stack; before pushing a letter, pop bigger letters from the top as long as another copy of them is still kept or still coming; at the end, drop letters from the top while they have another copy left (a shorter prefix is smaller)

**Complexity.** O(n).

<!-- code: stack_with_spares -->

## The general form

*Smallest subsequence under "keep at least one of each": a monotonic stack that only pops items with a spare copy.*

- 3816 Lexicographically Smallest String After Deleting Duplicate Characters.
- 316 Remove Duplicate Letters.

## Edge cases

- Duplicates at the end (they go).

## Related problems

- 316.
