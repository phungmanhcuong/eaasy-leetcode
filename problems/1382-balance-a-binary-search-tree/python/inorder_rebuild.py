class Solution:
    def balanceBST(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        values, stack, node = [], [], root
        while node or stack:  # inorder: the values come out sorted
            while node:
                stack.append(node)
                node = node.left
            node = stack.pop()
            values.append(node.val)
            node = node.right

        def build(lo: int, hi: int) -> Optional[TreeNode]:
            if lo > hi:
                return None
            mid = (lo + hi) // 2  # the middle value: half the values on each side
            return TreeNode(values[mid], build(lo, mid - 1), build(mid + 1, hi))

        return build(0, len(values) - 1)
