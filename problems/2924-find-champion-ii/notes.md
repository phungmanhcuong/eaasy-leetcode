## The task

The teams form a graph with no cycles. An edge `a → b` means `a` is stronger than `b`. Return the champion (the team that no one
is stronger than), or −1 if there is not exactly one.

## Background

**Count the unbeaten teams.** A team with no incoming edge is not beaten by anyone. If exactly one team is like that, it is the
champion: every other team is beaten by someone, and following "who beats whom" upwards always ends at an unbeaten team. If
there are two or more, no one is the single champion.

## Approaches

### 1. An edge a -> b means a beats b; the champion must have no incoming edge; if exactly one team has none, it is the champion, otherwise there is no single champion

**Complexity.** O(n + m).

<!-- code: unbeaten -->

## The general form

*"The one source" in a graph with no cycles: count the nodes with no incoming edge.*

- 2924 Find Champion II.
- 997 Find the Town Judge.

## Edge cases

- One team (it is the champion).

## Related problems

- 2923, 997.
