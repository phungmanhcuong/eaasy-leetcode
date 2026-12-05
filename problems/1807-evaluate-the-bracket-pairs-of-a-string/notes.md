## The task

Replace every `(key)` in the string by its value from `knowledge`, or by `?` if the key is unknown.

## Background

**A map and one scan.** At each `(`, read up to the matching `)` (brackets are never nested), look up the key,
and write the value. Copy other characters as they are.

## Approaches

### 1. Put the knowledge in a map; scan the string, and for each bracketed key write its value, or '?' if unknown

**Complexity.** O(n + size of the knowledge).

<!-- code: scan_brackets -->

## The general form

*Fill a template: scan once, look up each placeholder.*

- 1807 Evaluate the Bracket Pairs of a String.
- 1410 HTML Entity Parser.

## Edge cases

- Unknown keys (`?`).
- The same key many times.

## Related problems

- 1410.
