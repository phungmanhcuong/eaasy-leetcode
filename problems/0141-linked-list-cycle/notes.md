## The task

Decide whether a linked list contains a cycle: following `next` pointers from the head eventually returns to a
node already visited. The follow-up asks for O(1) extra memory.

## Background

**The sequence view.** Following `next` from the head is iterating a function: `x₀ = head`, `xᵢ₊₁ = next(xᵢ)`.
Either the walk ends at null, or some node repeats and the walk goes round a cycle for ever. Its shape is the
Greek letter ρ: a tail leading into a loop.

**Remember everything: a set.** Record each node; a node met twice proves a cycle. Nodes must be compared **by
identity**: two different nodes may hold equal values, and a list of equal values without a cycle must answer
false.

**Remember nothing: Floyd's two pointers.** Move one pointer by one step and another by two. If the list ends,
the fast pointer finds the end. If there is a cycle, both pointers eventually enter it; from then on the
distance from the fast one to the slow one (measured along the cycle) shrinks by exactly one per step, so the
fast pointer lands **on** the slow one; it cannot jump over it. With a tail of length `t` and a cycle of length
`c`, they meet within `t + c` steps: O(n) time, O(1) memory.

The technique works for **any** iterated function, not only lists: 202 Happy Number (digits squared), 287 Find
the Duplicate Number (array values as pointers), detecting periodic states in simulations, and Pollard's rho
method for factoring are the same algorithm.

**How the tests are written.** A cycle cannot be written as a plain list, so each case gives the values and
`pos`, the index the tail links back to (−1 for none). A small adapter next to the solutions builds that
structure; `pos` is not passed to the solution.

## Approaches

### 1. Floyd's two pointers (tortoise and hare)

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: floyd -->

### 2. Hash set of visited nodes

**Complexity.** O(n) time, O(n) space.

**Choose it when** memory is no concern, or the first repeated node itself is wanted (it is the cycle's
entrance: problem 142, with no extra reasoning).

<!-- code: hash_set -->

## The general form

*Does iterating a function from a start value ever repeat, and where?*

| Problem | The "next" function |
|---|---|
| 141 Linked List Cycle | `node.next` |
| 142 Linked List Cycle II | the same; find the entrance |
| 202 Happy Number | sum of the squares of the digits |
| 287 Find the Duplicate Number | `i → nums[i]` |
| 457 Circular Array Loop | `i → i + nums[i]` modulo n, with direction rules |
| 166 Fraction to Recurring Decimal | remainder → next remainder (a map gives the position) |

The same slow/fast pair with other stopping rules finds the middle of a list (876) and the k-th node from the
end (19).

## Edge cases

- Empty list; one node without a cycle; one node linked to itself.
- A cycle that covers the whole list, and one that involves only the last node.
- Equal values in an acyclic list.

## Related problems

- 142 Linked List Cycle II, 202 Happy Number, 287 Find the Duplicate Number, 876 Middle of the Linked List.
