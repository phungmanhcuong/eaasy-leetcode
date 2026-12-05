class Solution:
    def insertIntoMaxTree(self, root: Optional[TreeNode], val: int) -> Optional[TreeNode]:
        node = TreeNode(val)
        if not root or root.val < val:
            node.left = root  # the new value is the maximum: everything else lies to its left
            return node
        cur = root
        while cur.right and cur.right.val > val:
            cur = cur.right  # larger values stay above the new one
        node.left = cur.right  # the smaller rest of the spine comes before val in the array
        cur.right = node
        return root
