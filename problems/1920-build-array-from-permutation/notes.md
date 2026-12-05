## The task

`nums` is a permutation of `0 … n − 1`. Return `ans` with `ans[i] = nums[nums[i]]`.

## Background

**Look up twice.** (Doing it in place without extra space is possible by storing two values in one number, e.g.
`nums[i] + n · new value`, but a new array is clearer.)

## Approaches

### 1. Each answer is nums[nums[i]]

**Complexity.** O(n).

<!-- code: lookup_twice -->

## The general form

*Following a permutation: index into it.*

- 1920 Build Array from Permutation.
- 1929 Concatenation of Array.

## Edge cases

- The identity permutation.

## Related problems

- 1929.
