## The task

Track a royal family: `birth(parent, child)`, `death(name)`, and `getInheritanceOrder()`. The order is: the
king, then the oldest child and that child's whole family (in the same order), then the next child and their
family, and so on. Dead people are left out of the list, but their children still keep their place.

## Background

**The inheritance order is a pre-order walk of the family tree.** Visit a person, then each child's whole
family from oldest to youngest. That is exactly what the rule describes.

**Never remove the dead from the tree.** Their children still inherit through them. Just keep a set of the
dead and skip them when writing the list.

**Cost.** `birth` and `death` are O(1). Building the order visits everyone once: O(n). Using an explicit stack
avoids very deep recursion when the family is one long chain.

## Approaches

### 1. Keep each person's children in birth order and a set of the dead; the inheritance order is a pre-order walk from the king that skips the dead

**Complexity.** O(1) for `birth` and `death`, O(n) for `getInheritanceOrder`.

<!-- code: tree_preorder -->

## The general form

*Ordered lists defined by "a node, then each child's list": a pre-order tree walk.*

- 1600 Throne Inheritance.
- 589 N-ary Tree Preorder Traversal.

## Edge cases

- The king dies (left out, the family stays).
- Long chains of descendants.

## Related problems

- 589.
