class Solution:
    def findDuplicateSubtrees(self, root: Optional[TreeNode]) -> List[Optional[TreeNode]]:
        seen = defaultdict(int)  # serialisation -> how many subtrees have it
        res = []

        def serialize(node: Optional[TreeNode]) -> str:
            if not node:
                return "#"
            # value first, with separators: the string determines the subtree uniquely
            key = f"{node.val},{serialize(node.left)},{serialize(node.right)}"
            seen[key] += 1
            if seen[key] == 2:
                res.append(node)  # report each duplicated shape once: when its second copy is met
            return key

        serialize(root)
        return res
