## The task

Build any string with exactly `a` letters `'a'` and `b` letters `'b'` that contains neither `"aaa"` nor
`"bbb"`. (A solution is guaranteed to exist.)

## Background

**Greedy: spend the larger pile, unless that would make three in a row.**

```text
if the last two letters are equal:  write the other letter          (forced)
else:                               write the letter with more copies left
```

**Why it works.** The danger is being left with only one kind of letter and too many of them. Writing the
majority letter whenever allowed keeps the piles as balanced as possible: the difference shrinks by one per
free step and grows by at most one per forced step. A solution exists iff `max ≤ 2 · (min + 1)`; the greedy
writes the majority letter twice for each minority letter exactly when it has to, which achieves that bound.

**The forced branch never runs out** under the guarantee: if the last two letters are `aa` and no `b` were
left, the remaining `a`s could not be placed by any strategy.

**Block view.** Equivalent construction: while the piles differ, emit `"aab"` (two of the larger, one of the
smaller); once they are equal, emit `"ab"` pairs.

**Checking.** Many strings are valid; the tests verify the letter counts and the absence of `aaa` / `bbb`.

**Generalisations.** 1405 (longest happy string: three letters, no guarantee: stop when stuck), 767
(reorganise string: no two adjacent equal, by a max-heap of counts), 621 (task scheduler), 358.

## Approaches

### 1. Write the letter with more copies left, unless the last two letters are already that letter

**Complexity.** O(a + b) time.

<!-- code: greedy_majority -->

## The general form

*Arrange letters with a limit on runs: always take the most plentiful letter that is allowed.*

- 984 String Without AAA or BBB (two letters, runs ≤ 2).
- 1405 Longest Happy String (three letters).
- 767 Reorganize String, 1054 Distant Barcodes (runs ≤ 1).
- 621 Task Scheduler, 358 Rearrange String k Distance Apart.

## Edge cases

- One count zero (the other is at most 2).
- Equal counts (alternate).
- The extreme ratio `a = 2b + 2`.

## Related problems

- 1405 Longest Happy String, 767 Reorganize String, 621 Task Scheduler.
