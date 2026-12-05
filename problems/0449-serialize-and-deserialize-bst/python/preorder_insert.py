class Codec:
    def serialize(self, root: Optional[TreeNode]) -> str:
        vals = []
        stack = [root] if root else []
        while stack:  # iterative preorder
            node = stack.pop()
            vals.append(str(node.val))
            if node.right:
                stack.append(node.right)
            if node.left:
                stack.append(node.left)
        return ",".join(vals)

    def deserialize(self, data: str) -> Optional[TreeNode]:
        root = None
        for token in data.split(",") if data else []:
            v = int(token)
            if root is None:
                root = TreeNode(v)
                continue
            node = root  # ordinary BST insertion; in preorder a parent always arrives before its children
            while True:
                if v < node.val:
                    if node.left is None:
                        node.left = TreeNode(v)
                        break
                    node = node.left
                else:
                    if node.right is None:
                        node.right = TreeNode(v)
                        break
                    node = node.right
        return root
