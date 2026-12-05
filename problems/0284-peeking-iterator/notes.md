## The task

An iterator offers only `next()` and `hasNext()`. Wrap it in a `PeekingIterator` that additionally supports
`peek()`: return the element that the next call of `next()` would return, **without advancing**.

## Background

**The source cannot be un-read.** Calling the underlying `next()` consumes the element for good. To show it
without losing it, the wrapper must **hold it in a buffer** and hand it out when `next()` is finally called. A
one-element buffer is all the state that is needed; the design choice is *when* to fill it.

**Eager: always one element ahead.** Fill the buffer in the constructor and after every `next()`. Then `peek()`
returns the buffer, `next()` returns the buffer and refills it, and `hasNext()` says whether the buffer is
filled. Very simple; the cost is that the wrapper reads the source one step earlier than the caller asked,
which matters when reading has side effects or is expensive (a network stream, a generator with effects).

**Lazy: fetch only on `peek()`.** Leave the source alone until `peek()` is called; then take one element and
remember it. `next()` hands out the remembered element if there is one, otherwise it reads the source directly.
`hasNext()` is true if something is remembered or the source has more.

**"Is the buffer filled?" needs its own flag.** Using `null` (or `None`) as "empty" breaks as soon as the
source can legitimately produce `null`. A separate boolean keeps the wrapper generic.

**The adapter pattern.** The class wraps an object with a smaller interface and offers a richer one, keeping
the wrapped object's contract. One-element lookahead is exactly what a **lexer / parser** needs ("look at the
next token to decide, then consume it"), and what the merge of several iterators needs to compare heads
(problem 23, 281).

The follow-up asks for a generic version: nothing in either design depends on the element type.

## Approaches

### 1. Always hold the next element in a one-slot buffer

**Complexity.** O(1) per operation, O(1) space.

**Choose it when** asked this question; fewest cases.

<!-- code: eager_lookahead -->

### 2. Fetch the next element only when peek is called

**Complexity.** O(1) per operation, O(1) space.

**Choose it when** the source must not be read ahead of demand.

<!-- code: lazy_lookahead -->

## The general form

*Wrap an iterator to change how its elements are delivered:*

- 284 Peeking Iterator (one element of lookahead).
- 341 Flatten Nested List Iterator (a stack of iterators).
- 173 Binary Search Tree Iterator (a stack replaces the recursion).
- 281 Zigzag Iterator, 251 Flatten 2D Vector (several sources, one at a time).
- 900 RLE Iterator, 604 Design Compressed String Iterator (expand a compact representation on demand).

## Edge cases

- `peek()` several times in a row (always the same element).
- `hasNext()` after peeking at the last element (still true until `next()`).
- An empty source.
- Elements that are 0 (a falsy value must not be mistaken for "nothing buffered").

## Related problems

- 341 Flatten Nested List Iterator, 173 Binary Search Tree Iterator, 281 Zigzag Iterator, 251.
