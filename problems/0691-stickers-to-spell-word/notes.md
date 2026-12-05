## The task

Each sticker is a word; any number of copies of each sticker is available. Cut letters out of stickers and
rearrange them to spell `target`. Return the minimum number of stickers, or −1 if it is impossible.

## Background

A **covering problem** (set cover with multiplicities), NP-hard in general. It is feasible here because the
target is short (at most 15 letters): the state is "which part of the target is already covered".

**State as a bitmask of target positions.** `dp[mask]` = fewest stickers that cover exactly the positions in
`mask`. Applying a sticker to a state uses its letters on **uncovered** positions, greedily from left to right
(which position of two equal letters is covered first does not matter for what remains possible, as long as
the rule is consistent). Since a sticker only adds positions, `next ≥ mask`, and iterating masks in increasing
order processes every state before the states it leads to.

```text
dp[0] = 0
dp[apply(sticker, mask)] = min(…, dp[mask] + 1)
answer = dp[all positions]
```

Cost: 2¹⁵ states × 50 stickers × 15 positions.

**State as the multiset of remaining letters.** Top-down: `solve(remaining)` with `remaining` kept as a sorted
string (a canonical form: order is irrelevant). Two prunings make it fast:

- **only try stickers that contain the first remaining letter.** That letter must be supplied by some sticker;
  deciding now which one loses nothing and removes the many permutations of the same sticker multiset;
- memoise on the remaining string.

**Useful preprocessing:** drop letters of stickers that do not occur in the target; drop stickers dominated by
another sticker (every relevant letter count ≤ the other's).

**Why greedy fails.** Choosing the sticker that covers the most uncovered letters is the classic set-cover
heuristic; it has no optimality guarantee, because a locally best sticker can leave letters that need two more
stickers where a different first choice would need one. The DP examines every choice.

## Approaches

### 1. DP over subsets of target positions: apply each sticker to every reachable subset

**Complexity.** O(2ᵗ · s · t) for a target of length `t` and `s` stickers.

**Choose it when** asked this question; fully mechanical.

<!-- code: bitmask_dp -->

### 2. Memoised search on the remaining letters; only stickers containing the first remaining letter are tried

**Complexity.** Exponential in the worst case, far fewer states in practice.

**Choose it when** the reachable states are few; shows the pruning idea.

<!-- code: memo_remaining -->

## The general form

*Cover a small universe with reusable sets at minimum cost: DP over subsets of the universe.*

- 691 Stickers to Spell Word (positions of the target).
- 1125 Smallest Sufficient Team (skills; each person used once).
- 638 Shopping Offers (a vector of needs instead of a set).
- 847 Shortest Path Visiting All Nodes, 943 Find the Shortest Superstring (subset × last element).
- 322 Coin Change (the one-dimensional relative).

## Edge cases

- A target letter that no sticker contains (−1).
- A letter needed more often than any single sticker provides (several copies).
- One sticker that covers the whole target.

## Related problems

- 1125 Smallest Sufficient Team, 638 Shopping Offers, 322 Coin Change, 383 Ransom Note.
