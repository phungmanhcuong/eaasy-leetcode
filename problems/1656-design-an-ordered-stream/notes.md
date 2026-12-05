## The task

Values with ids `1 … n` arrive in any order. After each insert, return the longest run of values that can now
be output **in id order**, starting from the first id not output yet.

## Background

**Keep a pointer to the next id to output.** Store each value at its id. After an insert, move the pointer
forward while the value at it is present, collecting those values.

Each id is passed by the pointer once, so all inserts together cost O(n).

## Approaches

### 1. Store values by id; keep a pointer to the next id to output and move it forward while the values there are present

**Complexity.** O(1) amortised per insert.

<!-- code: array_and_pointer -->

## The general form

*Output things in order as they arrive out of order: a buffer plus a "next expected" pointer.*

- 1656 Design an Ordered Stream.
- 1603 Design Parking System.

## Edge cases

- Values arriving in order (each insert outputs one).
- The last missing id unlocking a long run.

## Related problems

- 1603.
