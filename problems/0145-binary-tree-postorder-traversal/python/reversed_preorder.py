class Solution:
    def postorderTraversal(self, root: Optional[TreeNode]) -> List[int]:
        res = []
        stack = [root] if root else []
        while stack:
            node = stack.pop()
            res.append(node.val)  # collects "node, right, left"
            if node.left:
                stack.append(node.left)  # pushed first, so the RIGHT subtree is handled first
            if node.right:
                stack.append(node.right)
        return res[::-1]  # reversed: left, right, node
