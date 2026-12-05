class CBTInserter:
    def __init__(self, root: Optional[TreeNode]):
        self.root = root
        self.open = deque()  # nodes with fewer than two children, in level order
        queue = deque([root])
        while queue:
            node = queue.popleft()
            if not node.left or not node.right:
                self.open.append(node)
            if node.left:
                queue.append(node.left)
            if node.right:
                queue.append(node.right)

    def insert(self, val: int) -> int:
        node = TreeNode(val)
        parent = self.open[0]  # the first node in level order that has room
        if not parent.left:
            parent.left = node
        else:
            parent.right = node
            self.open.popleft()  # now complete
        self.open.append(node)  # the new node will take children after all the earlier ones
        return parent.val

    def get_root(self) -> Optional[TreeNode]:
        return self.root
