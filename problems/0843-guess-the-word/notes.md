## The task

An interactive problem. A secret six-letter word is one of the given unique words. `master.guess(word)`
returns the number of positions in which `word` matches the secret exactly (or −1 if the word is not in the
list). Find the secret within a limited number of guesses (10 to 30).

## Background

**Every reply eliminates candidates.** If guessing `g` returns `m`, the secret is a word `w` with
`matches(g, w) = m`: every other candidate can be discarded. In particular, `g` itself is discarded unless
`m = 6`. Repeating "guess, filter" always terminates, because the candidate set shrinks.

**Which word to guess?** A guess partitions the remaining candidates into up to 7 groups by the reply they
would produce (0 … 6 matches). After the reply only one group survives. A good guess makes the groups
**small**; a bad guess leaves one huge group.

- **Random candidate:** on average cuts the set quickly; usually enough for the test data, but depends on luck.
- **Minimax (used here):** for each candidate compute the size of its **largest** group and guess the one
  where that worst case is smallest. This is the idea of Knuth's Mastermind strategy. It costs O(n²) match
  computations per guess: with n = 100, trivial.
- **A lighter heuristic:** random six-letter words usually share **no** position (probability (25/26)⁶ ≈ 80 %),
  so the "0 matches" group is typically the largest; choosing the word with the fewest zero-match partners
  approximates minimax.

No strategy can guarantee success for every conceivable word list within 10 guesses; the problem states that a
reasonable strategy suffices, and the evaluation checks success on the given lists.

**Interactive problems.** The input is hidden behind an API with a budget of calls: the algorithm must choose
queries that gain the most information (binary search is the ideal case: 374, 278; this problem and 1095 are
further examples). Locally the API is simulated: the tests wrap the secret in a `Master` object that counts the
guesses.

## Approaches

### 1. Guess the candidate whose worst-case answer leaves the fewest candidates; keep only the words consistent with the reply

**Complexity.** O(n²) per guess for choosing, O(n) for filtering.

<!-- code: minimise_worst_group -->

## The general form

*Identify a hidden item with few queries: keep the set of consistent candidates, choose queries that split it
evenly.*

- 843 Guess the Word (replies 0-6: up to seven groups).
- 374 Guess Number Higher or Lower, 278 First Bad Version (two groups: binary search).
- 375 Guess Number Higher or Lower II (minimax cost by DP).
- 1095 Find in Mountain Array, 702 Search in a Sorted Array of Unknown Size (limited API calls).
- 299 Bulls and Cows (computing the reply).

## Edge cases

- A single word (one guess).
- Words that share no position with most others (replies of 0 carry little information).
- Words differing in one letter (many replies of 5).
- The secret guessed on the first try.

## Related problems

- 374 Guess Number Higher or Lower, 375, 299 Bulls and Cows, 1095.
