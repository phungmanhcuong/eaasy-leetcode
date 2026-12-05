## The task

Decide whether a string can be cut into a sequence of dictionary words. A word may be used any number of times.

## Background

**Greedy matching fails in both directions.** Taking the longest matching word first fails on
`"aaaaaaa"` with `{aaaa, aaa}`… and taking the shortest fails on `"catsanddog"`-like inputs. The right split
cannot be chosen locally.

**Trying all splits is exponential.** A plain recursion ("try every dictionary word at the current position")
revisits the same position through different paths. For `"aaaa…ab"` with words `a, aa, aaa, …` the number of
paths to each position doubles, and none succeeds.

**The state is just a position.** Whether the rest of the string can be segmented depends only on *where* the
rest starts, not on how the part before was cut. So there are `n + 1` sub-problems:

```text
ok[i] = true  if for some j < i:   ok[j]  and  s[j..i) is a dictionary word
ok[0] = true
```

"The prefix up to `i` works if some earlier good prefix can be extended by one word." This is the boolean member
of the family seen in problem 91 (count the ways) and 132 (fewest pieces): a DP over prefixes by the **last
piece**.

**Two ways to look for the last piece.**

- loop over **start positions** `j` and test `s[j..i)` in a hash set; only the last `L` positions matter, where
  `L` is the longest word length;
- loop over the **dictionary words** and test whether the string ends (or continues) with each.

Which is faster depends on whether the dictionary or the word length is small. With a **trie** of the
dictionary, all words starting at a position are found in one walk.

## Approaches

### 1. Can each prefix be segmented? Try every last word

**Complexity.** `n` positions × at most `L` candidate starts, each a hash lookup of a substring up to length L:
O(n · L²) character operations (n ≤ 300, L ≤ 20).

**Choose it when** asked this question.

<!-- code: dp_prefix -->

### 2. Recursion from each position with memo

`can(start)`: try each dictionary word as the next word. The memo makes each position cost one pass over the
dictionary.

**Complexity.** O(n · m · L) for `m` words; the same order for these limits.

**Choose it when** you start from "try each word" and add the memo; it also explores only reachable positions.

<!-- code: memo_recursion -->

## The general form

See the tables in problems 91 and 132: *cut a sequence into valid pieces; decide, count or optimise by the last
piece.*

- 139 Word Break (decide), 140 Word Break II (list all), 472 Concatenated Words (this problem for each word
  against the others).
- 2707 Extra Characters in a String (minimise what is left over).
- 1048 Longest String Chain, 720 Longest Word in Dictionary: other "built from dictionary words" problems.
- This is also the **unbounded knapsack** shape with order: positions are amounts, words are items (compare 322
  Coin Change, 377 Combination Sum IV).

## Edge cases

- A word that must be used more than once.
- A short word that blocks the right split, and a long word that does.
- A string that is itself a dictionary word.
- Inputs built to make an unmemoised search exponential.

## Related problems

- 140 Word Break II, 472 Concatenated Words, 91 Decode Ways, 132 Palindrome Partitioning II, 322 Coin Change.
