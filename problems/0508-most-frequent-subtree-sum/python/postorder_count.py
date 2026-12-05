class Solution:
    def findFrequentTreeSum(self, root: Optional[TreeNode]) -> List[int]:
        count = Counter()  # subtree sum -> how many subtrees have it

        def total(node: Optional[TreeNode]) -> int:
            if not node:
                return 0
            s = node.val + total(node.left) + total(node.right)  # children first, then this node
            count[s] += 1
            return s

        total(root)
        best = max(count.values())
        return [s for s, c in count.items() if c == best]
