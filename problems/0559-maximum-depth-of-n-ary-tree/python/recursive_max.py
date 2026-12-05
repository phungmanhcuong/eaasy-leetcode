class Solution:
    def maxDepth(self, root: "Node") -> int:
        if not root:
            return 0
        # this node plus the deepest subtree below it
        return 1 + max((self.maxDepth(child) for child in root.children), default=0)
