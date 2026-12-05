## The task

A valid parentheses string splits uniquely into **primitive** parts (valid strings that cannot be split
further). Remove the outermost pair of parentheses of every primitive part.

## Background

**Depth tells which brackets are outermost.** Keep the current nesting depth while scanning:

- an opening bracket is outermost iff the depth **before** it is 0;
- a closing bracket is outermost iff the depth **after** it is 0.

Copy every other bracket.

**Primitive parts = returns to depth 0.** The string is cut wherever the balance comes back to zero; the
counter finds these points implicitly, with no stack and no substring handling.

**Balance / depth as the universal tool for one bracket type:** validity (20 with one type), 921 (insertions
needed), 1614 (maximum depth), 856 (score of parentheses: contributions by depth), 1111 (split by depth
parity), 1249.

## Approaches

### 1. Track the nesting depth: keep an opening bracket unless it opens depth 1, and a closing bracket unless it closes depth 1

**Complexity.** O(n) time.

<!-- code: depth_counter -->

## The general form

*One bracket type: everything follows from the running depth.*

- 1021 Remove Outermost Parentheses.
- 1614 Maximum Nesting Depth of the Parentheses.
- 856 Score of Parentheses, 1111 Maximum Nesting Depth of Two Valid Parentheses Strings.
- 921 Minimum Add to Make Parentheses Valid.

## Edge cases

- Primitive parts `()` (they vanish).
- A single deeply nested part.
- Several parts in a row.

## Related problems

- 1614, 856 Score of Parentheses, 20 Valid Parentheses.
