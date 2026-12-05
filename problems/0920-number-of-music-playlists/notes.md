## The task

Count the playlists of `goal` songs chosen from `n` different songs such that **every song is played at least
once** and a song may be **replayed only after `k` other songs** have been played since its last play. Answer
modulo 10⁹ + 7.

## Background

**What must the state remember?** Which specific songs were used does not matter, only **how many distinct
songs** have appeared: by symmetry all songs are interchangeable. So

```text
ways[i][j] = number of playlists of length i that use exactly j different songs
```

**The last song is either new or a replay.**

- **New:** the first `i − 1` positions used `j − 1` songs; the new one is any of the `n − (j − 1)` unused
  songs:

```text
ways[i−1][j−1] · (n − j + 1)
```

- **Replay:** the first `i − 1` positions already used `j` songs. The last `k` positions of a valid playlist
  hold `k` **different** songs (otherwise the gap rule would be violated), and none of them may be repeated
  now: `j − k` choices (if positive):

```text
ways[i−1][j] · max(j − k, 0)
```

Start from `ways[0][0] = 1`; the answer is `ways[goal][n]` ("every song at least once" = exactly `n` distinct
songs at the end).

**Why "the last k are distinct" holds.** Any two plays of the same song are separated by at least `k` other
plays, so no song appears twice within any window of `k + 1` consecutive positions.

**Sanity checks.** `goal = n` forces a permutation: `n!` (16 songs → 16! mod p). `n = 1`, `goal > 1`, `k ≥ 1`:
impossible.

**A closed form exists** by inclusion-exclusion over the set of songs actually used
(`Σ (−1)^(n−j) C(n, j) · f(j)` with `f(j)` = playlists using at most `j` given songs), but the DP is the
natural solution.

**Pattern.** *Count sequences with a coverage requirement: DP on (length, number of distinct items so far),
multiplying by the number of choices for "new" and for "old".* It also counts surjections (Stirling numbers of
the second kind arise with `k = 0`), and appears in 1220-style and 629-style counting.

## Approaches

### 1. DP over (songs placed, distinct songs used): the next song is new, or an old one outside the last k

**Complexity.** O(goal · n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: dp_length_and_distinct -->

### 2. The same recurrence top-down

**Complexity.** O(goal · n) time and space.

<!-- code: memo_top_down -->

## The general form

*Counting DP where the state is (length, how many distinct items used):*

- 920 Number of Music Playlists (new or replay with a gap).
- 1639-style word formation, 2318 Number of Distinct Roll Sequences (state = last items).
- 62 Unique Paths, 70 Climbing Stairs (simpler counting DPs).
- 1155 Number of Dice Rolls With Target Sum.
- 2338 Count the Number of Ideal Arrays (distinct values and positions separated).

## Edge cases

- `goal = n` (permutations: n!).
- `k = 0` (any replay allowed: surjections from positions to songs).
- `n = 1` with `goal > 1` and `k ≥ 1` (0).
- `k` close to `n` (replays only after almost all songs).

## Related problems

- 1155 Number of Dice Rolls With Target Sum, 629 K Inverse Pairs Array, 2318.
