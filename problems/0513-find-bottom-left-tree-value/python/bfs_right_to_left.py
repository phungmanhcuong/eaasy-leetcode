class Solution:
    def findBottomLeftValue(self, root: Optional[TreeNode]) -> int:
        queue = deque([root])
        node = root
        while queue:
            node = queue.popleft()
            if node.right:
                queue.append(node.right)  # right before left: every level is visited from right to left
            if node.left:
                queue.append(node.left)
        return node.val  # the last node of the last level, read right to left: its leftmost node
