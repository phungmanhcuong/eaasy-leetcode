class Solution:
    def invertTree(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        queue = deque([root] if root else [])
        while queue:
            node = queue.popleft()
            node.left, node.right = node.right, node.left  # swap the two children of this node
            if node.left:
                queue.append(node.left)
            if node.right:
                queue.append(node.right)
        return root
