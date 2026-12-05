## The task

Build a browser history with `visit(url)`, `back(steps)` and `forward(steps)`. Visiting a new page clears all
forward history. Back and forward move as far as possible and return the current page.

## Background

**One list and two positions.** Keep all pages in a list, the index of the page shown now (`current`), and
the index of the last page you could go forward to (`last`).

- `visit`: move one step forward, write the new page there, and set `last` to it (this throws away the old
  forward pages without deleting them: they are just past `last` now).
- `back` / `forward`: move `current`, but not below 0 or above `last`.

Every call is O(1). (Two stacks also work, but moving many steps then costs O(steps).)

## Approaches

### 1. Keep the pages in a list with a current position and a last-valid position; visiting cuts off the forward history

**Complexity.** O(1) per call.

<!-- code: list_and_pointer -->

## The general form

*Undo/redo history: a list plus a current position and an end marker.*

- 1472 Design Browser History.
- 155 Min Stack.

## Edge cases

- Going back or forward further than possible.
- Visiting after going back (forward history disappears).

## Related problems

- 155.
