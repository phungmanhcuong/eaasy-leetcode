## The task

Apply `k` replacement operations to a string **simultaneously**: operation `j` replaces `sources[j]` by
`targets[j]` if `sources[j]` occurs in the **original** string at `indices[j]`; otherwise it does nothing. The
operations are guaranteed not to overlap.

## Background

**"Simultaneously" means: all conditions and positions refer to the original string.** If the operations were
applied one after another on the changing string, an earlier replacement of a different length would shift
every later index. Two standard ways to stay consistent:

**1. Decide first, build afterwards.** Check every operation against the original string and note, per start
index, which operation applies. Then write the output in one left-to-right pass: at an index with an applicable
operation emit the target and jump over the source's length; otherwise copy one character. Linear, and the
output is assembled with a builder.

**2. Work from right to left.** Sort the operations by index in **decreasing** order and replace in place. A
replacement changes only the text at and after its index, so the indices of the remaining operations (all
further left) remain valid. Simple; each replacement copies the string, O(k·n) overall.

**Matching without substring copies.** `startsWith(source, i)` compares in place and safely handles a source
that would extend past the end of the string.

**The idea in general.** Batch edits to a sequence must be applied either against a frozen copy (building a
new result) or back to front. The same holds for deleting several indices from an array, applying text
patches, or inserting into a list while iterating over it.

## Approaches

### 1. Record which operation matches at each index, then build the result left to right

**Complexity.** O(n + total length of the sources) time, O(n) space.

**Choose it when** asked this question.

<!-- code: match_table_then_build -->

### 2. Apply the operations in decreasing order of index so that earlier positions stay valid

**Complexity.** O(k log k) for sorting plus O(n) per replacement.

**Choose it when** the string is short and brevity matters.

<!-- code: replace_from_the_right -->

## The general form

*Several position-based edits at once: decide on the original, then rebuild; or edit from the right.*

- 833 Find And Replace in String.
- 1109-style batched updates (difference arrays), 2381 Shifting Letters II.
- 1410 HTML Entity Parser (scan and substitute).
- 443 String Compression (read and write pointers on the same array).
- 616 / 758 Add Bold Tag in String (mark positions first, then emit).

## Edge cases

- Operations given in arbitrary order.
- A source that does not match (no change).
- A source that would extend beyond the end of the string.
- Targets longer or shorter than their sources.

## Related problems

- 616 Add Bold Tag in String, 1410 HTML Entity Parser, 2381.
