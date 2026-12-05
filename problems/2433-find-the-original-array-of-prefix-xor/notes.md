## The task

`pref[i]` is the XOR of `arr[0..i]`. Recover `arr`.

## Background

**Undo one step.** `pref[i] = pref[i − 1] XOR arr[i]`. XOR-ing both sides with `pref[i − 1]` gives
`arr[i] = pref[i] XOR pref[i − 1]`, just like differences undo prefix sums.

## Approaches

### 1. pref[i] = pref[i - 1] XOR arr[i], and XOR undoes itself, so arr[i] = pref[i] XOR pref[i - 1]

**Complexity.** O(n).

<!-- code: xor_neighbours -->

## The general form

*Undo a running total: the difference (or XOR) of neighbours.*

- 2433 Find The Original Array of Prefix Xor.
- 1310 XOR Queries of a Subarray.

## Edge cases

- One number.

## Related problems

- 1310.
