## The task

A boolean expression uses `0`, `1`, `&`, `|` and brackets; it is evaluated left to right (no priority between `&`
and `|`). One operation changes a digit (`0 ↔ 1`) or an operator (`& ↔ |`). Return the fewest operations that
change the final value.

## Background

**Carry two numbers for every sub-expression:** its value, and the cheapest cost to flip that value.

**Combining `a & b`:**

- both 1 (value 1): flip either side to 0 → `min(cost a, cost b)`;
- both 0 (value 0): flipping both costs too much; instead change `&` to `|` (1) and flip one side → `1 + min`;
- one 1, one 0 (value 0): change `&` to `|` → `1`.

`a | b` is the mirror image. A single digit costs 1 to flip.

**Evaluate with two stacks** (values and operators). Whenever a digit or a closing bracket completes a value and an
operator is waiting, combine the top two values right away; that gives left-to-right order.

## Approaches

### 1. Evaluate the expression left to right with stacks; every sub-expression carries its value and the cheapest cost to flip it; combine two parts with simple rules for & and |

**Complexity.** O(n).

<!-- code: value_and_cost -->

## The general form

*Questions about changing an expression's result: evaluate it while carrying extra facts about each part.*

- 1896 Minimum Cost to Change the Final Value of Expression.
- 1106 Parsing A Boolean Expression.
- 224 Basic Calculator.

## Edge cases

- A single digit (1).
- Nested brackets.

## Related problems

- 1106, 224.
