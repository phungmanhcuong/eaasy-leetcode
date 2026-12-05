class Solution:
    def findMode(self, root: Optional[TreeNode]) -> List[int]:
        modes = []
        prev = None  # the previous value in sorted order
        streak = best = 0  # current run of equal values; the longest run so far

        def inorder(node: Optional[TreeNode]) -> None:
            nonlocal prev, streak, best
            if not node:
                return
            inorder(node.left)
            streak = streak + 1 if node.val == prev else 1
            if streak > best:
                best = streak
                modes.clear()  # a strictly longer streak: the earlier modes are beaten
                modes.append(node.val)
            elif streak == best:
                modes.append(node.val)
            prev = node.val
            inorder(node.right)

        inorder(root)
        return modes
