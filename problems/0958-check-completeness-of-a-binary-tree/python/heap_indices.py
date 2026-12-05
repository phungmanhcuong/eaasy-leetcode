class Solution:
    def isCompleteTree(self, root: Optional[TreeNode]) -> bool:
        stack = [(root, 1)]
        count = largest = 0
        while stack:
            node, index = stack.pop()
            count += 1
            largest = max(largest, index)
            if node.left:
                stack.append((node.left, 2 * index))
            if node.right:
                stack.append((node.right, 2 * index + 1))
        return largest == count  # the indices 1..count are all used
