## The task

The paths form one line of cities (A → B → C → …). Return the final city: the one with no path leaving it.

## Background

**Collect every starting city.** The destination is the one end city that is never a start.

## Approaches

### 1. The destination is the only city that never appears as the start of a path

**Complexity.** O(n).

<!-- code: city_without_exit -->

## The general form

*Find the end of a chain: the node with no outgoing edge.*

- 1436 Destination City.
- 997 Find the Town Judge.

## Edge cases

- A single path.

## Related problems

- 997.
