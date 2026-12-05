## The task

Is there a block of `m` numbers that appears `k` or more times in a row (back to back, no gaps)?

## Background

**Compare each value with the value `m` steps before it.** If a block of length `m` repeats `k` times, then
across the last `(k − 1) · m` positions every value equals the one `m` steps earlier. And the other way
round: such a stretch means the block in front of it repeats.

So count how many positions in a row match their partner `m` steps back; the answer is yes when that count
reaches `(k − 1) · m`.

**Simple alternative:** for every start, compare the next `k` blocks directly. With `n ≤ 100`, that is fast
too.

## Approaches

### 1. A block of length m repeats k times exactly when (k - 1) * m positions in a row each equal the value m positions earlier

**Complexity.** O(n) time, O(1) space.

<!-- code: match_m_back -->

## The general form

*Repeated blocks: compare each item with the one a block-length earlier.*

- 1566 Detect Pattern of Length M Repeated K or More Times.
- 459 Repeated Substring Pattern.

## Edge cases

- A block that repeats only `k − 1` times.
- Copies separated by other values.

## Related problems

- 459.
