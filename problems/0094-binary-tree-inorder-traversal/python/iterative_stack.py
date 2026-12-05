class Solution:
    def inorderTraversal(self, root: Optional[TreeNode]) -> List[int]:
        res = []
        stack = []  # nodes whose left side is being visited
        node = root
        while node or stack:
            while node:  # go left as far as possible
                stack.append(node)
                node = node.left
            node = stack.pop()  # its left side is done: visit it
            res.append(node.val)
            node = node.right  # then its right side
        return res
