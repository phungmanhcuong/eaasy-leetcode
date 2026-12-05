## The task

A file system starts in the main folder. Each log is `"../"` (go up, unless already in the main folder),
`"./"` (stay), or `"x/"` (go into child folder `x`). How many steps does it take to get back to the main
folder afterwards?

## Background

**Only the depth matters.** Count how deep you are. The answer is that depth: each `"../"` goes up one level.

## Approaches

### 1. Keep the folder depth: '../' goes up one (not above the main folder), './' stays, anything else goes down one

**Complexity.** O(n) time, O(1) space.

<!-- code: track_depth -->

## The general form

*Paths with "up" and "down": a depth counter (or a stack if the names matter).*

- 1598 Crawler Log Folder.
- 71 Simplify Path.

## Edge cases

- Going up from the main folder (stays at 0).

## Related problems

- 71.
