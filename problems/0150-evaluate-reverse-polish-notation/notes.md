## The task

Evaluate an arithmetic expression given in **Reverse Polish Notation**: each operator comes after its two
operands. The operators are `+ - * /`; division truncates towards zero. The expression is valid.

## Background

**Postfix notation.** `(2 + 1) * 3` is written `2 1 + 3 *`. No parentheses and no precedence rules are needed:
the order of the tokens alone fixes the order of evaluation. This is why stack machines (the Java virtual
machine, PostScript, old HP calculators) use it, and why a compiler turns an expression into this form.

**It is the postorder of the expression tree.** An expression is a tree: operators are inner nodes, numbers are
leaves. Postfix lists a node after both its subtrees (problem 145). Evaluating a tree bottom-up needs each
node's two results at the moment the node is reached; a **stack** provides exactly that:

- a number: push it;
- an operator: pop the right operand, pop the left operand, push the result.

At the end the stack holds one value, the answer.

**Three details where the mistakes are.**

1. **Operand order.** The operand popped first is the **right** one. It does not matter for `+` and `*`, and it
   does for `−` and `/`: `5 3 -` is 2.
2. **Is this token a number?** `"-11"` is a number and `"-"` is an operator. Test for the four operators, not for
   a leading minus sign.
3. **Division.** "Truncate towards zero" is what Java's `/` does on integers. Python's `//` **floors**
   (`-7 // 2 == -4`), and `int(a / b)` goes through floating point, which loses precision for large values.
   Compute the quotient of the absolute values and attach the sign.

**The recursive reading.** Read the tokens from the **end**: the last token is the root of the tree. If it is an
operator, the tokens before it are its right operand's expression followed (to the left) by its left operand's;
evaluate them recursively, right first. One moving index is all the state.

## Approaches

### 1. Stack of operands

**Complexity.** One push or one pop-pop-push per token: O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: stack -->

### 2. Recursive evaluation from the last token

**Complexity.** O(n) time; the recursion depth is the height of the expression tree, up to O(n).

**Choose it when** you want to show the tree structure; it is the same method that parses prefix notation read
from the front.

<!-- code: recursive_from_end -->

## The general form

*Evaluate an expression with a stack:*

| Problem | What is on the stack |
|---|---|
| 150 Evaluate Reverse Polish Notation | operands |
| 224 Basic Calculator (`+ −` and parentheses) | signs and partial sums at each open parenthesis |
| 227 Basic Calculator II (`+ − * /`) | terms; `*` and `/` combine with the top |
| 772 Basic Calculator III | both: operator stack + operand stack (shunting-yard) |
| 394 Decode String, 726 Number of Atoms | partial results per nesting level |
| 1106 Parsing A Boolean Expression | operands of each open call |

Converting infix to postfix is Dijkstra's shunting-yard algorithm: an operator stack ordered by precedence; its
output is the input of this problem.

## Edge cases

- A single number.
- Negative number tokens.
- Subtraction and division operand order.
- Division with a negative result (truncation, not flooring).

## Related problems

- 224 / 227 / 772 Basic Calculator, 145 Binary Tree Postorder Traversal, 20 Valid Parentheses, 394 Decode String.
