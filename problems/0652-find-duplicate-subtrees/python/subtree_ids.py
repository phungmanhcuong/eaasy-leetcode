class Solution:
    def findDuplicateSubtrees(self, root: Optional[TreeNode]) -> List[Optional[TreeNode]]:
        id_of = {}  # (value, left id, right id) -> id of that shape
        count = defaultdict(int)
        res = []

        def ident(node: Optional[TreeNode]) -> int:
            """A small integer equal for two subtrees exactly when they are identical; 0 for None."""
            if not node:
                return 0
            triple = (node.val, ident(node.left), ident(node.right))  # constant size
            me = id_of.setdefault(triple, len(id_of) + 1)
            count[me] += 1
            if count[me] == 2:
                res.append(node)
            return me

        ident(root)
        return res
