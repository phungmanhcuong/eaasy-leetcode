## The task

A binary tree is serialised in preorder, writing `#` for every null child, with commas between the tokens.
Decide whether a given string is a correct serialisation of some tree, **without building the tree**.

## Background

**Slots.** Think of the serialisation as filling places where a node is expected:

- at the start there is **one** slot (for the root);
- every token **fills one** slot;
- a real node **opens two** new slots (its children); `#` opens none.

The string is valid exactly when

1. a slot is available whenever a token arrives (the count never hits zero while tokens remain), and
2. no slot is left at the end.

Condition 1 is what rejects `"9,#,#,1"`: after three tokens the tree is complete, and the `1` has nowhere to go.
Checking only the final count would not be enough in general (`"#,1,#"` ends with … in fact any count that
reaches zero early must be rejected at that point).

In graph terms this is degree counting: every node except the root consumes one edge from its parent, and every
non-null node provides two edges; in a full binary tree with `k` real nodes there are exactly `k + 1` nulls.
The slot counter is that identity checked prefix by prefix.

**The grammar view: reduction.** A tree is either `#` or `value tree tree`. Reading tokens onto a stack, the
pattern "value, #, #" on top is a finished subtree and can be **replaced by a single `#`** (for its parent it
behaves like a completed child). A valid serialisation reduces to exactly one `#`. This is a tiny
shift-reduce parser, the technique behind expression and markup validation.

Both methods read the tokens once. The multi-digit values are why the string must be split on commas rather than
read character by character.

## Approaches

### 1. Count open slots: a node fills one and a non-null node opens two

**Complexity.** O(n) time; O(1) extra state (the split itself makes a token array; scanning for commas avoids
even that).

**Choose it when** asked this question.

<!-- code: count_slots -->

### 2. Stack: replace 'node, #, #' by '#' until one '#' is left

**Complexity.** O(n) time and space; each token is pushed once and each reduction removes two.

**Choose it when** you prefer the argument "collapse finished subtrees".

<!-- code: stack_reduce -->

## The general form

*Validate a preorder-style encoding with a counter of pending items:*

- 331 Verify Preorder Serialization of a Binary Tree (slots).
- 20 Valid Parentheses, 921 (open brackets).
- 255 Verify Preorder Sequence in Binary Search Tree (a stack of ancestors and a lower bound).
- 297 Serialize and Deserialize Binary Tree, 449: the encoding that this problem validates.
- 1028 Recover a Tree From Preorder Traversal, 385 Mini Parser: parsing with an explicit stack.

## Edge cases

- `"#"` alone (the empty tree is valid).
- A complete tree followed by more tokens.
- A missing child at the end.
- Values with several digits.

## Related problems

- 297 Serialize and Deserialize Binary Tree, 255, 20 Valid Parentheses, 144 Binary Tree Preorder Traversal.
