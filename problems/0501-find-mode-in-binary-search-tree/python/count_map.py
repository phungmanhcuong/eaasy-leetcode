class Solution:
    def findMode(self, root: Optional[TreeNode]) -> List[int]:
        count = Counter()
        stack = [root]
        while stack:
            node = stack.pop()
            if node:
                count[node.val] += 1
                stack.append(node.left)
                stack.append(node.right)
        best = max(count.values())
        return [v for v, c in count.items() if c == best]
