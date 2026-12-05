class BSTIterator:
    def __init__(self, root: Optional[TreeNode]):
        self.values = []
        self.pos = 0
        stack = []
        node = root
        while node or stack:  # ordinary inorder traversal
            while node:
                stack.append(node)
                node = node.left
            node = stack.pop()
            self.values.append(node.val)
            node = node.right

    def next(self) -> int:
        self.pos += 1
        return self.values[self.pos - 1]

    def hasNext(self) -> bool:
        return self.pos < len(self.values)
