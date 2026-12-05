## The task

Alice and Bob take turns removing a block of consecutive numbers, never the whole array, until one number is left. Alice wants it large, Bob small.
Alice starts. Return the last number.

## Background

**Alice can finish at once.** Removing everything except the first number (or the last) is one allowed block. So she gets at least
`max(first, last)`.

**She cannot get more.** One block can never contain both ends, so after any move of hers that leaves two or more numbers, an original end is still an
end. Bob then removes everything but the smaller end, which is at most that original end, and so at most `max(first, last)`.

## Approaches

### 1. Alice can end the game at once by removing everything except the first or the last number; after any other move of hers, one original end is still an end and Bob can keep the smaller end; so the answer is max(first, last)

**Complexity.** O(1).

<!-- code: better_end -->

## The general form

*Games where the first player can end it at once: compare that with what the opponent can force otherwise.*

- 3828 Final Element After Subarray Deletions.
- 877 Stone Game.

## Edge cases

- One number.

## Related problems

- 877.
