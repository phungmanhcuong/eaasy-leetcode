class Solution:
    def bstToGst(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        total = 0  # sum of all values larger than or equal to the current node's
        stack = []
        node = root
        while node or stack:
            while node:
                stack.append(node)
                node = node.right  # larger values first
            node = stack.pop()
            total += node.val
            node.val = total
            node = node.left
        return root
