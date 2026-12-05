## The task

Build an array with `a[0] = 0`, `a[1] = 1`, `a[2i] = a[i]` and `a[2i + 1] = a[i] + a[i + 1]`, up to index `n`.
Return its largest value.

## Background

**Just build it.** Each value only needs values at smaller indexes, so fill from left to right.

(These numbers form *Stern's diatomic sequence*.)

## Approaches

### 1. Build the array with the given rule (even index: copy, odd index: sum of two) and take the largest value

**Complexity.** O(n).

<!-- code: build_array -->

## The general form

*Sequences defined from earlier terms: fill an array in order.*

- 1646 Get Maximum in Generated Array.
- 509 Fibonacci Number.

## Edge cases

- `n = 0` and `n = 1`.

## Related problems

- 509.
