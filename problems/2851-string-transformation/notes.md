## The task

One operation cuts off a non-empty suffix of `s` (shorter than `s`) and puts it in front. Count the ways to turn `s` into `t`
with exactly `k` operations (`k` up to 10¹⁵), modulo 10⁹ + 7.

## Background

**Every operation is a rotation.** Moving a suffix of length `l` to the front rotates `s` by `l` places, with `l` from 1 to
`n − 1`. After `k` operations, only the **total** rotation (mod `n`) matters.

**Which totals are good?** Rotation by `p` turns `s` into `t` exactly when `t` starts at position `p` in `s + s`. KMP finds all
those positions in O(n). Rotation 0 is special, so count it separately.

**How many sequences reach each total?** Each step adds 1 to `n − 1` (never 0). By symmetry, every non-zero total is reached by
the same number of sequences. Solving the small recurrence gives

```text
ending at 0:            ((n-1)^k + (n-1)(-1)^k) / n
ending at one other p:  ((n-1)^k - (-1)^k) / n
```

Division by `n` is done with a modular inverse. The answer adds these counts over the good totals.

## Approaches

### 1. Every operation is a rotation by 1..n-1 places; count the rotations that turn s into t with KMP; the number of k-step sequences that end at a given total rotation has a closed formula ((n - 1)^k +/- ...) / n

**Complexity.** O(n + log k).

<!-- code: rotation_formula -->

## The general form

*Repeated moves on a cycle where only the total matters: count the targets, then use a closed formula (or a 2 × 2 matrix
power).*

- 2851 String Transformation.
- 796 Rotate String.

## Edge cases

- `t` is not a rotation of `s` (0).
- `s` repeats itself, so several rotations give `t`.

## Related problems

- 796.
