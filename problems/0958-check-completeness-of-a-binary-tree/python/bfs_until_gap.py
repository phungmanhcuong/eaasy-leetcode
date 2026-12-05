class Solution:
    def isCompleteTree(self, root: Optional[TreeNode]) -> bool:
        queue = deque([root])
        gap = False
        while queue:
            node = queue.popleft()
            if not node:
                gap = True  # from here on only missing positions may follow
            else:
                if gap:
                    return False  # a node after a missing position
                queue.append(node.left)
                queue.append(node.right)
        return True
