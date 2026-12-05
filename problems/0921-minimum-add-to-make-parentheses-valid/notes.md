## The task

Return the minimum number of parentheses that must be **inserted** (anywhere) to make a string of `(` and `)`
valid.

## Background

**Match greedily; count what cannot be matched.** Scan left to right keeping `open`, the number of `(` not yet
closed.

- `(` → `open += 1`.
- `)` with `open > 0` → it closes the most recent open bracket: `open −= 1`.
- `)` with `open = 0` → nothing can ever match it (a partner must stand to its **left**): one `(` has to be
  inserted.

At the end each of the `open` remaining `(` needs one `)`. The answer is the number of unmatched brackets of
both kinds.

**Why this is the minimum.** Every unmatched bracket needs its own inserted partner (one insertion cannot
serve two), and inserting exactly those partners suffices. Greedy matching leaves the fewest unmatched
brackets: matching a `)` with an available `(` never hurts.

**With one bracket type the stack degenerates to a counter.** The stack version cancels `()` pairs and
returns the stack size; after cancellation the stack always looks like `)))…(((`.

**The balance view.** With `(` = +1 and `)` = −1, `added` is how far the running balance dips below zero and
`open` is the final balance after those repairs. The same counter decides validity (20 with one type), drives
1249 (remove the minimum), 32 (longest valid) and 678 (with wildcards: a range of balances).

## Approaches

### 1. One pass with the number of open brackets waiting; a closing bracket with nothing open needs an insertion

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: balance_counter -->

### 2. Stack: cancel every matching pair, count what is left

**Complexity.** O(n) time and space.

<!-- code: stack_of_unmatched -->

## The general form

*Repair a bracket string: count or remove the unmatched ones.*

- 921 Minimum Add to Make Parentheses Valid (insert).
- 1249 Minimum Remove to Make Valid Parentheses (delete, return the string).
- 1541 Minimum Insertions to Balance a Parentheses String (`(` needs `))`).
- 301 Remove Invalid Parentheses (all minimal results).
- 20 Valid Parentheses, 32 Longest Valid Parentheses, 678.

## Edge cases

- Already valid (0).
- Only one kind of bracket (the length).
- `)(` (both are unmatched: order matters).

## Related problems

- 1249, 1541, 20 Valid Parentheses, 678 Valid Parenthesis String.
