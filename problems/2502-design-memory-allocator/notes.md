## The task

Memory has `n` cells. `allocate(size, mID)` finds the leftmost block of `size` free cells in a row, gives them to `mID`,
and returns where it starts (or −1). `freeMemory(mID)` frees every cell of `mID` and returns how many there were. One id
can own several blocks.

## Background

**Small limits, so simulate.** With at most 1,000 cells and 1,000 calls, keep one array saying who owns each cell.

- `allocate`: walk the cells counting free cells in a row; the first time the count reaches `size`, that block is the
  leftmost fit.
- `freeMemory`: clear every cell with that id.

## Approaches

### 1. Keep an array saying which id owns each cell (0 = free); allocate scans for the first run of free cells long enough; freeMemory clears every cell with that id

**Complexity.** O(n) per call.

<!-- code: scan_memory -->

## The general form

*First-fit allocation: scan for the first run of free slots that is long enough.*

- 2502 Design Memory Allocator.
- 2296 Design a Text Editor.

## Edge cases

- Freeing an id that owns nothing (0).
- One id with several blocks.

## Related problems

- 2296.
