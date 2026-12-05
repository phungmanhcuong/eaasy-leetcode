## The task

Replace the six HTML entities `&quot; &apos; &amp; &gt; &lt; &frasl;` in a text by the characters they stand
for. Anything else stays.

## Background

**Scan once, left to right.** At each `&`, check whether one of the six names starts there. If yes, write
its character and jump past the name; if not, copy the `&`.

**Why not several "replace all" calls?** Replacing `&amp;` first would turn `&amp;gt;` into `&gt;`, and a
later replacement would wrongly turn that into `>`. A single left-to-right scan never looks at text it has
already produced. (If you do use replace calls, `&amp;` must go **last**.)

## Approaches

### 1. Scan the text; at every '&' check whether one of the six entities starts here and replace it, otherwise copy the character

**Complexity.** O(n) (six short names checked at each `&`).

<!-- code: scan_for_entities -->

## The general form

*Decode tokens in a text in one pass, so replaced text is never re-read.*

- 1410 HTML Entity Parser.
- 1108 Defanging an IP Address.
- 394 Decode String.

## Edge cases

- `&amp;gt;` (becomes `&gt;`, not `>`).
- Unknown names such as `&nbsp;`.
- No entities at all.

## Related problems

- 1108, 394.
