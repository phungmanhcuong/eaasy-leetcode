## The task

Each round removes the first copy of every letter `a` to `z` that is still in the string. Return the string just before the round that
makes it empty.

## Background

**Each round takes one copy of every letter.** So a letter that appears `f` times disappears in round `f`. The last round removes the
letters with the highest count, and just before it, each of them has only its **last** copy left. Keep those last copies, in order.

## Approaches

### 1. Each round removes the first copy of every letter, so the letters left at the end are those with the highest count, and the copy that survives is each one's last copy; output them in the order of those last copies

**Complexity.** O(n).

<!-- code: top_letters_by_last -->

## The general form

*Rounds that remove one copy of each kind: think in counts, the most frequent kinds last longest.*

- 3039 Apply Operations to Make String Empty.
- 2870 Minimum Number of Operations to Make Array Empty.

## Edge cases

- All letters different (the whole string).

## Related problems

- 2870.
