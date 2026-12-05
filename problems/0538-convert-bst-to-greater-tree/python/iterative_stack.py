class Solution:
    def convertBST(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        stack = []
        node = root
        total = 0
        while node or stack:
            while node:  # go as far right as possible
                stack.append(node)
                node = node.right
            node = stack.pop()  # the largest key not yet visited
            total += node.val
            node.val = total
            node = node.left
        return root
