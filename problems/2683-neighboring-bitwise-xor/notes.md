## The task

`derived[i] = original[i] XOR original[i + 1]` (wrapping around at the end). Given `derived`, could a binary `original`
exist?

## Background

**Every original value is used twice** (once with its left neighbour, once with its right). XOR-ing all of `derived`
therefore cancels everything: a real `original` always gives 0.

**And 0 is enough.** Pick `original[0] = 0` and fill in the rest one by one from `derived`. The last check (wrapping back to
the start) works out exactly when the total XOR is 0.

## Approaches

### 1. Each original value appears in exactly two derived values, so XOR-ing all derived values gives 0 for any real original; and if it is 0, starting from original[0] = 0 always works

**Complexity.** O(n).

<!-- code: xor_of_all -->

## The general form

*Neighbour XORs around a circle: the total XOR must be 0.*

- 2683 Neighboring Bitwise XOR.
- 2433 Find The Original Array of Prefix Xor.

## Edge cases

- One number (it must be 0).

## Related problems

- 2433.
