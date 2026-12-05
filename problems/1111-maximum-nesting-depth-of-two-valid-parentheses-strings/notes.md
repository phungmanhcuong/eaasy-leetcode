## The task

Split a valid parentheses string into two disjoint subsequences `A` and `B`, **both valid**, such that
`max(depth(A), depth(B))` is as small as possible. Return, for each character, 0 if it goes to `A` and 1 if
it goes to `B`. Any optimal split is accepted.

## Background

**Lower bound.** If the string has depth `D`, some point is nested inside `D` open pairs; these `D` pairs
are distributed over two groups, so one group has depth at least `⌈D / 2⌉`.

**Achieving it: alternate by depth.** Give every matched pair the group `depth mod 2`, where `depth` is the
nesting level of the pair (1 for outermost). Then:

- a pair's opening and closing brackets get the same label (they have the same depth), and the brackets of
  one group, read in order, are properly nested: both groups are valid;
- the pairs of one parity nested around any point are at most `⌈D / 2⌉`.

**Implementation with a counter.** For `(`: increment the depth, then label with `depth % 2`. For `)`:
label with `depth % 2`, then decrement. The order of the two operations is what gives a closing bracket its
partner's depth.

**Checking.** The split is not unique: the tests verify that both groups are valid and that the larger
depth equals `⌈D / 2⌉`.

**The depth counter again** (see [problem 1021](../1021-remove-outermost-parentheses/README.md)): with one
bracket type, every question about structure reduces to the running depth.

## Approaches

### 1. Assign each bracket to group (its nesting depth mod 2): both groups stay valid and the depth is halved

**Complexity.** O(n) time.

<!-- code: depth_parity -->

## The general form

See [problem 1021](../1021-remove-outermost-parentheses/README.md).

- 1111 Maximum Nesting Depth of Two Valid Parentheses Strings.
- 1614 Maximum Nesting Depth of the Parentheses.
- 1021 Remove Outermost Parentheses, 856 Score of Parentheses.
- 921 Minimum Add to Make Parentheses Valid.

## Edge cases

- The empty string.
- Depth 1 (everything may go to one group).
- Odd depth (the groups differ by one level).

## Related problems

- 1614, 1021, 856.
