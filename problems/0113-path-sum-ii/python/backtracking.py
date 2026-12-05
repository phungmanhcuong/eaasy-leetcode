class Solution:
    def pathSum(self, root: Optional[TreeNode], targetSum: int) -> List[List[int]]:
        res = []
        path = []

        def walk(node: Optional[TreeNode], rest: int) -> None:
            if not node:
                return
            path.append(node.val)  # step onto the node
            rest -= node.val
            if not node.left and not node.right and rest == 0:
                res.append(path[:])  # copy: the shared path keeps changing
            walk(node.left, rest)
            walk(node.right, rest)
            path.pop()  # step back

        walk(root, targetSum)
        return res
