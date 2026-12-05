class CBTInserter:
    def __init__(self, root: Optional[TreeNode]):
        self.nodes = [root]  # all nodes in level order: a heap layout
        for node in self.nodes:  # the list grows while it is being read
            if node.left:
                self.nodes.append(node.left)
            if node.right:
                self.nodes.append(node.right)

    def insert(self, val: int) -> int:
        node = TreeNode(val)
        index = len(self.nodes)  # the position the new node takes
        parent = self.nodes[(index - 1) // 2]
        if index % 2 == 1:
            parent.left = node  # odd indices are left children
        else:
            parent.right = node
        self.nodes.append(node)
        return parent.val

    def get_root(self) -> Optional[TreeNode]:
        return self.nodes[0]
