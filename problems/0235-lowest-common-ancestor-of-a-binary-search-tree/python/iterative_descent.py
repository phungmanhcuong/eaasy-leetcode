class Solution:
    def lowestCommonAncestor(self, root: "TreeNode", p: "TreeNode", q: "TreeNode") -> "TreeNode":
        node = root
        while True:
            if p.val < node.val and q.val < node.val:
                node = node.left  # both targets are smaller: the answer is in the left subtree
            elif p.val > node.val and q.val > node.val:
                node = node.right  # both are larger
            else:
                return node  # they split here, or one of them is this node
