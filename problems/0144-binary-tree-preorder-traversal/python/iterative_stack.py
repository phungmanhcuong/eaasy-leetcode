class Solution:
    def preorderTraversal(self, root: Optional[TreeNode]) -> List[int]:
        res = []
        stack = [root] if root else []
        while stack:
            node = stack.pop()
            res.append(node.val)
            if node.right:
                stack.append(node.right)  # pushed first, so it is handled after the whole left subtree
            if node.left:
                stack.append(node.left)
        return res
