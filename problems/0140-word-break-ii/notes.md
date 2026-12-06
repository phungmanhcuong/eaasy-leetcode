## The task

Insert spaces into a string so that every part is a dictionary word. Return all possible sentences. A word may
be used several times.

## Background

[Problem 139](../0139-word-break/README.md) decided *whether* a segmentation exists, with a DP over positions.
Listing all of them is an enumeration, exponential in the worst case (`"aaa…a"` with `{a, aa}` has
Fibonacci-many sentences), so the goal is: **spend time only on sentences that exist.**

The danger is the input that has *no* sentence but an exponential number of partial ones: `"aaaa…ab"` with
`{a, aa, aaa}`. A naive backtracking explores every way to cut the `a`s before discovering, each time, that the
final `b` cannot be matched.

Two standard defences, each a general technique:

**1. Memoise the results of sub-problems.** Let `sentences(i)` return the list of all sentences for the suffix
starting at `i`. Each position is solved once; a position with no sentences returns an empty list immediately on
later visits. The memo stores lists of strings, so memory is proportional to the output (and the same suffix
sentence is shared by many results).

**2. Decide first, enumerate second.** Run problem 139's DP from the back: `good[i]` = "the suffix from `i` can
be segmented". Then backtrack forwards, and step to a position only if it is `good`. Every partial sentence the
search builds can be completed, so the running time is proportional to the output. This is the pattern of problem
126 (BFS layers, then walk only along shortest-path edges): **a table that says where success is still possible,
and a search that never leaves that region.**

**The base case.** The empty suffix has exactly one sentence: the empty one. Returning an empty *list* there
would make every result vanish (compare the base cases of problems 22, 78 and 95).

## Approaches

### 1. Recursion that returns all sentences of a suffix, with memo

**Complexity.** Proportional to the total size of all lists built; exponential when the output is.

**Choose it when** asked this question: closest to the definition.

<!-- code: memo_sentences -->

### 2. Reachability table first, then backtracking over good positions only

**Complexity.** O(n²) lookups for the table, then time proportional to the output; O(n) extra memory besides
the output, plus the set of dictionary words.

**Choose it when** memory matters, or sentences should be produced one at a time (a generator) instead of
materialising lists for every suffix.

<!-- code: prune_then_backtrack -->

## The general form

See "all optimal / all valid solutions" in problem 126: *a decision or optimisation table + an enumeration
guided by it.*

- 140 Word Break II, 131 Palindrome Partitioning (table of palindromes), 126 Word Ladder II (BFS layers).
- 472 Concatenated Words: only the decision, for many strings.
- 301 Remove Invalid Parentheses, 282 Expression Add Operators: enumeration with pruning but no small state.

## Edge cases

- No segmentation exists (the result is an empty list, found quickly).
- A word used more than once.
- The whole string is a word as well as a concatenation of others.

## Related problems

- 139 Word Break, 131 Palindrome Partitioning, 126 Word Ladder II, 472 Concatenated Words.
