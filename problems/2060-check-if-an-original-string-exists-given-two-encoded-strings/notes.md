## The task

An original string of letters was encoded by replacing some pieces with their lengths, written as numbers (digit runs
are at most 3 long). Given two encoded strings, could they come from the same original string?

## Background

**Read both strings at the same time.** A number stands for that many unknown letters ("wildcards"). Keep one
counter: `diff` = how many more wildcards `s1` has waiting than `s2`.

**What to do at each step:**

- `s1` shows digits: a digit run like `123` can mean 1, 12 or 123 followed by more numbers, so try each length of
  number; add it to `diff`.
- `s2` shows digits: the same, but subtract.
- `s1` has wildcards waiting (`diff > 0`) and `s2` shows a letter: a wildcard can be any letter, so match it.
- `s2` has wildcards waiting: the same the other way round.
- No wildcards waiting: both letters must be equal.

Both strings are done and `diff = 0`: they match.

**Memoise** on `(i, j, diff)`. The strings have at most 40 characters, so the number of states stays manageable.

## Approaches

### 1. Read both strings at once, remembering how many more wildcard letters one side has than the other; a digit run can be cut into numbers in several ways; letters are compared only when neither side has wildcards waiting; memoise on (i, j, difference)

**Complexity.** O(n1 · n2 · D) states, where `D` is the number of possible differences.

<!-- code: match_with_difference -->

## The general form

*Matching two patterns with wildcards: walk both with a "who is ahead, by how much" counter.*

- 2060 Check if an Original String Exists Given Two Encoded Strings.
- 408 Valid Word Abbreviation.
- 44 Wildcard Matching.

## Edge cases

- Different total lengths.
- A digit run that must be split into several numbers.

## Related problems

- 408, 44.
