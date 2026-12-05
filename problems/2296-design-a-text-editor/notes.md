## The task

Design a text editor with a cursor:

- `addText(text)`: type text at the cursor;
- `deleteText(k)`: delete up to `k` letters left of the cursor; return how many were deleted;
- `cursorLeft(k)` / `cursorRight(k)`: move the cursor up to `k` places; return the last 10 letters left of the cursor (or
  fewer if there are fewer).

## Background

**Split the text at the cursor into two stacks.** The left stack holds the text before the cursor; the right stack holds
the text after it, backwards (so its top is the letter right after the cursor).

- Typing pushes onto the left stack; deleting pops from it.
- Moving the cursor moves letters from one stack's top to the other's.

Each call only touches about `k` letters, never the whole text.

## Approaches

### 1. Keep the text left of the cursor and the text right of it (stored backwards) as two stacks; typing and deleting touch only the left stack, and moving the cursor moves letters between the stacks

**Complexity.** O(k) per call.

<!-- code: two_stacks -->

## The general form

*Editing at a cursor: two stacks meeting at the cursor.*

- 2296 Design a Text Editor.
- 1472 Design Browser History.

## Edge cases

- Moving past either end.
- Deleting more than is there.

## Related problems

- 1472.
