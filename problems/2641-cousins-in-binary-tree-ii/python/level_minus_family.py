class Solution:
    def replaceValueInTree(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        root.val = 0  # the root has no cousins
        level = [root]
        while level:
            next_sum = sum(c.val for v in level for c in (v.left, v.right) if c)  # the whole next level
            nxt = []
            for v in level:
                family = sum(c.val for c in (v.left, v.right) if c)
                for c in (v.left, v.right):
                    if c:
                        c.val = next_sum - family  # everyone on that level except the siblings
                        nxt.append(c)
            level = nxt
        return root
