class Solution:
    def getTargetCopy(self, original: TreeNode, cloned: TreeNode, target: TreeNode) -> TreeNode:
        stack = [(original, cloned)]  # pairs of nodes at the same place in both trees
        while stack:
            a, b = stack.pop()
            if a is target:
                return b  # compare node identity, not values: values may repeat in general
            if a.left:
                stack.append((a.left, b.left))
            if a.right:
                stack.append((a.right, b.right))
        return None
