## The task

Alice and Bob take turns (Alice first) taking any one stone. Each stone is worth `aliceValues[i]` to Alice and
`bobValues[i]` to Bob. With perfect play, return 1 if Alice ends with more points, −1 if Bob does, 0 for a tie.

## Background

**Taking a stone does two things:** you gain your value for it, and the other player can no longer gain
theirs. So, judged by "my points minus your points", stone `i` is worth `aliceValues[i] + bobValues[i]` to
**whoever takes it**, the same for both players.

**So both players take the stone with the biggest sum.** Sort the stones by `alice + bob`, from largest to
smallest, and let the players take them in turn.

**Related stone games:** 877, 1406, 1690.

## Approaches

### 1. Taking a stone gives you your value and denies the other player theirs, so both players take stones in order of alice + bob value

**Complexity.** O(n log n).

<!-- code: sort_by_sum -->

## The general form

*Games where every pick both helps you and hurts the opponent: rank items by the combined effect.*

- 1686 Stone Game VI.
- 877 Stone Game.

## Edge cases

- One stone (Alice takes it).
- Equal totals (a tie).

## Related problems

- 877.
