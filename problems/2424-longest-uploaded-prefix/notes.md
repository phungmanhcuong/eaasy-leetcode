## The task

Videos numbered 1 to `n` are uploaded in any order. `longest()` returns the largest `i` such that videos 1 to `i` are all
uploaded.

## Background

**The prefix only grows.** Keep its length. After an upload, move it forward while the next video is already uploaded.
Each video is passed over only once in total, so this is fast overall.

## Approaches

### 1. Mark uploaded videos; keep the length of the uploaded prefix and move it forward over uploaded videos after each upload

**Complexity.** O(1) amortised per call.

<!-- code: move_pointer -->

## The general form

*A boundary that only moves one way: a pointer that never goes back.*

- 2424 Longest Uploaded Prefix.
- 1656 Design an Ordered Stream.

## Edge cases

- Video 1 uploaded last.

## Related problems

- 1656.
