class Solution:
    def pathSum(self, root: Optional[TreeNode], targetSum: int) -> List[List[int]]:
        res = []
        # each stack entry owns its own path
        stack = [(root, targetSum - root.val, [root.val])] if root else []
        while stack:
            node, rest, path = stack.pop()
            if not node.left and not node.right and rest == 0:
                res.append(path)
            for child in (node.left, node.right):
                if child:
                    stack.append((child, rest - child.val, path + [child.val]))
        return res
