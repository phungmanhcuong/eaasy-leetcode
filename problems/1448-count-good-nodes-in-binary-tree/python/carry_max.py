class Solution:
    def goodNodes(self, root: TreeNode) -> int:
        good = 0
        stack = [(root, -inf)]  # (node, largest value on the path above it)
        while stack:
            node, path_max = stack.pop()
            if node.val >= path_max:
                good += 1  # nothing above it is bigger
            nxt = max(path_max, node.val)
            for child in (node.left, node.right):
                if child:
                    stack.append((child, nxt))
        return good
