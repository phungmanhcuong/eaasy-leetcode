## The task

For each number, find the **second** number to its right that is bigger than it (−1 if there is none).

## Background

**Two stacks.**

- `first`: indexes still waiting for their first bigger number, as in the usual "next greater element" stack.
- `second`: indexes that already met one bigger number and wait for a second.

**For each new number `x`:**

1. It answers every index on `second` with a smaller value: `x` is their second bigger number.
2. It is the first bigger number for the smaller indexes on `first`. Move them to `second`, keeping their order, so
   `second` stays sorted. (Moving them after step 1 matters: `x` cannot be both their first and second.)
3. Push `x` onto `first`.

Each index moves at most twice, so this is O(n).

## Approaches

### 1. One stack holds indexes still waiting for their first bigger number, a second holds those waiting for their second; a new number answers the second stack, then moves the smaller ones from the first stack (in order) onto the second

**Complexity.** O(n).

<!-- code: two_stacks -->

## The general form

See [problem 496](../0496-next-greater-element-i/README.md): next greater element with a monotonic stack; a second stack
gives the second greater.

- 2454 Next Greater Element IV.
- 496 Next Greater Element I.

## Edge cases

- Equal numbers (not bigger).

## Related problems

- 496.
