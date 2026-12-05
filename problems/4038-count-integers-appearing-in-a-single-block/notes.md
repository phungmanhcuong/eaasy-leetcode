## The task

Count the values whose copies all sit together in one block.

## Background

**Span versus count.** From a value's first copy to its last there are `last − first + 1` positions. The copies form one block exactly when all those
positions hold the value, that is when this length equals the number of copies.

## Approaches

### 1. A value forms one block exactly when (last position - first position + 1) equals its number of copies

**Complexity.** O(n).

<!-- code: span_equals_count -->

## The general form

*"All copies together": compare a value's span with its count.*

- 4038 Count Integers Appearing in a Single Block.
- 1748 Sum of Unique Elements.

## Edge cases

- Values that appear once (always special).

## Related problems

- 1748.
