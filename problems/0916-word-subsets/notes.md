## The task

`b` is a *subset* of `a` if every letter of `b` occurs in `a` at least as often as in `b`. A word of `words1`
is *universal* if **every** word of `words2` is a subset of it. Return the universal words.

## Background

**Testing each pair is too slow.** 10⁴ words on each side would be 10⁸ subset tests. The trick is to collapse
`words2` into **one** requirement.

**Merging requirements: the maximum per letter.** A word `a` must satisfy, for every `b` in `words2` and every
letter `c`: `count_a[c] ≥ count_b[c]`. All these conditions for one letter are equivalent to the single
strongest one:

```text
need[c] = max over b in words2 of count_b[c]
a is universal  ⇔  count_a[c] ≥ need[c] for all 26 letters
```

**Maximum, not sum.** The requirements overlap: `["lo", "eo"]` needs one `o`, not two. Summing the counts is
the standard mistake (it answers "does `a` contain all the words of `words2` side by side").

**Cost.** One pass over `words2` to build `need`, one pass over `words1` to filter: linear in the total
number of letters.

**`Counter` algebra in Python.** `|` takes the per-key maximum (union of multisets), `&` the minimum
(intersection), `-` subtracts and drops non-positive results: `need − Counter(w)` is empty exactly when `w`
covers the requirement.

**The pattern** *"must dominate every vector in a set" = "must dominate their coordinate-wise maximum"*
appears wherever constraints are per-coordinate lower bounds: 2085-style counting, resource requirements,
748 (a single requirement), 1160.

## Approaches

### 1. Combine words2 into one requirement (the maximum count per letter); keep the words of words1 that cover it

**Complexity.** O(total letters of both lists) time, O(1) space (26 counters).

<!-- code: max_requirement_then_filter -->

## The general form

See [problem 748](../0748-shortest-completing-word/README.md): multiset containment by letter counts.

- 916 Word Subsets (many requirements merged by maximum).
- 748 Shortest Completing Word, 383 Ransom Note (one requirement).
- 1002 Find Common Characters (the per-letter **minimum** over all words).
- 1160 Find Words That Can Be Formed by Characters.
- 76 Minimum Window Substring.

## Edge cases

- The same letter required by several words of `words2` (take the largest demand, do not add).
- A word of `words2` needing more copies than any word has (empty result).
- Duplicates in `words2`.

## Related problems

- 1002 Find Common Characters, 748 Shortest Completing Word, 383 Ransom Note.
