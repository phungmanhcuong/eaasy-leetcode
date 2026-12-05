## The task

Start with an array of all 1s. One step replaces any element by the **sum of the whole array**. Can you
reach the given target array?

## Background

**Work backwards.** Going forwards there are many choices. Backwards there is only one: the element changed
last is the **largest** one, because it was set to the sum of everything, which is bigger than any other
element. Before that step it was `largest − rest`, where `rest` is the sum of the other elements.

So repeatedly: take the largest, replace it by `largest − rest`. Stop when everything is 1 (success) or
something becomes impossible (it would drop to 0 or below).

**Speed up with modulo.** If one value is huge and the rest are small (like `[1, 1000000000]`), subtracting
`rest` one time at a time takes forever. The same element stays the largest for many steps in a row, so jump
straight to `largest mod rest`.

**Special cases.**

- `rest == 1`: e.g. `[x, 1]` can always be reduced to `[1, 1]`: possible.
- `largest ≤ rest`, `rest == 0` or `largest mod rest == 0`: impossible.

**Working backwards from a target** also solves 780 (reaching points: the same modulo trick), 991, 2139.

## Approaches

### 1. Undo the steps from the target: the largest value was made last, so replace it by (largest - rest), using modulo to skip repeats

**Complexity.** O(n log n · log max) time, O(n) space.

<!-- code: reverse_with_heap -->

## The general form

See [problem 991](../0991-broken-calculator/README.md): reverse the process from the target, where each step
is forced.

- 1354 Construct Target Array With Multiple Sums.
- 780 Reaching Points.
- 991 Broken Calculator.

## Edge cases

- A single element (only `[1]` works).
- Two elements with a 1 (always possible).
- Equal elements other than 1 (impossible).

## Related problems

- 780, 991.
