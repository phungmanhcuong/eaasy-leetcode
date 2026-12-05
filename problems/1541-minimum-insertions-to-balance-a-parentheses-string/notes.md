## The task

In this problem every `(` must be closed by **two** `)` in a row: `"())"` is balanced. Return the fewest
characters to insert to make the string balanced.

## Background

**Scan once, as with normal brackets** ([problem 921](../0921-minimum-add-to-make-parentheses-valid/README.md)),
counting how many `(` are still open.

- `(`: one more open.
- `)`: it needs a second `)` right after it. If there is none, insert one. Then this `))` closes an open
  `(`; if none is open, insert a `(`.

At the end, each `(` still open needs `))` inserted: 2 each.

## Approaches

### 1. Scan once, counting how many '(' still need their '))'; add insertions for a lone ')' or a ')' with no '(' to close

**Complexity.** O(n) time, O(1) space.

<!-- code: open_count -->

## The general form

See [problem 921](../0921-minimum-add-to-make-parentheses-valid/README.md): count what is open and fix
problems as soon as they appear.

- 1541 Minimum Insertions to Balance a Parentheses String.
- 921 Minimum Add to Make Parentheses Valid.
- 1963 Minimum Number of Swaps to Make the String Balanced.

## Edge cases

- Only `(` (2 each).
- A lone `)` between pairs.

## Related problems

- 921, 1963.
