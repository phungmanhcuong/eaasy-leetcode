## The task

With an initial `power` and score 0, each token can be played once, in one of two ways: **face up** (pay its
value in power, gain 1 point) or **face down** (give 1 point, gain its value in power). Return the maximum
score reachable.

## Background

**Every point costs or yields the same; the tokens differ only in power.** So:

- when buying a point, pay as **little** power as possible: the smallest token;
- when selling a point, receive as **much** power as possible: the largest token.

**Sort and use two pointers.** `lo` at the smallest unused token, `hi` at the largest.

```text
if power ≥ a[lo]:            play it face up            (score + 1)
elif score > 0 and lo < hi:  play a[hi] face down       (score − 1, power + a[hi])
else: stop
```

Track the **best score seen**, not the final one: a trade temporarily lowers the score.

**Why `lo < hi` for a trade.** Selling a point for the last remaining token cannot be followed by any
purchase: it only loses a point.

**Correctness (exchange argument).** In any optimal play, the multiset of tokens bought face up can be
replaced by the cheapest ones and those sold by the most expensive ones without lowering the score or making
a step infeasible.

**Pattern.** *Sort, then consume cheap items from one end and valuable ones from the other:* 881 (boats to
save people), 1877, 2410, 455 (assign cookies).

## Approaches

### 1. Sort; spend power on the cheapest token for a point, and when stuck trade a point for the most expensive token

**Complexity.** O(n log n) time.

<!-- code: two_pointers -->

## The general form

See [problem 881](../0881-boats-to-save-people/README.md): greedy over a sorted array from both ends.

- 948 Bag of Tokens (buy low, sell high).
- 881 Boats to Save People (lightest with heaviest).
- 455 Assign Cookies, 2410 (match smallest feasible).
- 1877 Minimize Maximum Pair Sum in Array.
- 870 Advantage Shuffle (sacrifice the weakest against the strongest).

## Edge cases

- No tokens; power too small for any token (0).
- Enough power for everything (n).
- A trade that would use the last token (not worth it).
- The maximum score reached before the end of the play.

## Related problems

- 881 Boats to Save People, 870 Advantage Shuffle, 455 Assign Cookies.
