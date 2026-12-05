class Solution:
    def preorder(self, root: "Node") -> List[int]:
        res = []

        def visit(node: "Node") -> None:
            if not node:
                return
            res.append(node.val)  # the node first
            for child in node.children:
                visit(child)  # then every subtree, left to right

        visit(root)
        return res
