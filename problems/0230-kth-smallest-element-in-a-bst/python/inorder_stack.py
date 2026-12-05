class Solution:
    def kthSmallest(self, root: Optional[TreeNode], k: int) -> int:
        stack = []
        node = root
        while True:
            while node:  # go left as far as possible
                stack.append(node)
                node = node.left
            node = stack.pop()  # the next value in ascending order
            k -= 1
            if k == 0:
                return node.val
            node = node.right
