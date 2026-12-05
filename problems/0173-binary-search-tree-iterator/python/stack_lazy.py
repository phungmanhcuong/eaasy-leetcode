class BSTIterator:
    def __init__(self, root: Optional[TreeNode]):
        self.stack = []  # nodes whose value is still to come, smallest on top
        self._push_left_spine(root)

    def next(self) -> int:
        node = self.stack.pop()  # the smallest value not returned yet
        self._push_left_spine(node.right)  # everything in its right subtree comes next
        return node.val

    def hasNext(self) -> bool:
        return bool(self.stack)

    def _push_left_spine(self, node: Optional[TreeNode]) -> None:
        while node:
            self.stack.append(node)
            node = node.left
