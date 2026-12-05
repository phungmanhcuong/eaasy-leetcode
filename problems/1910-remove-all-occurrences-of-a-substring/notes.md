## The task

Repeatedly remove the leftmost occurrence of `part` from `s` until none is left. Return the result.

## Background

**A stack does it in one pass.** Add letters one at a time to the result. Whenever the result **ends** with `part`,
cut it off. Removing it can bring earlier letters next to later ones, forming a new `part`; that is caught when the
later letters arrive. This gives the same result as repeatedly removing the leftmost occurrence.

**Faster for long `part`:** KMP states kept on the stack make each step O(1).

## Approaches

### 1. Build the result one letter at a time; whenever it ends with `part`, cut that ending off

**Complexity.** O(n · |part|).

<!-- code: build_and_cut -->

## The general form

*Repeated removal of a pattern: build with a stack and check its end.*

- 1910 Remove All Occurrences of a Substring.
- 1047 Remove All Adjacent Duplicates In String.
- 1717 Maximum Score From Removing Substrings.

## Edge cases

- Nested occurrences (`axxyyb`).

## Related problems

- 1047, 1717.
