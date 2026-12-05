## The task

Every second, all `"01"` pairs in the binary string become `"10"` at the same time. Return how many seconds until no
`"01"` is left.

## Background

**The 1s move left past the 0s.** In the end, all 1s are at the front. A 1 with `z` zeros before it needs at least `z`
seconds, since it moves one step per second.

**Jams.** A 1 cannot move into the place of the 1 right ahead of it in the same second, so it may have to wait. Its finish
time is at least one second after the 1 ahead of it. So:

```text
time = max(time of the previous 1 + 1, zeros before this 1)
```

1s with no zeros before them never move.

## Approaches

### 1. Each 1 must move past every 0 before it, one step per second, and can't overtake the 1 ahead; so its finish time is max(zeros before it, previous 1's time + 1)

**Complexity.** O(n).

<!-- code: ones_wait -->

## The general form

*Items moving in a queue: finish time = max(own distance, the one ahead + 1).*

- 2380 Time Needed to Rearrange a Binary String.
- 2337 Move Pieces to Obtain a String.

## Edge cases

- Already done (0).
- Several 1s stuck behind each other.

## Related problems

- 2337.
