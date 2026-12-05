class Solution:
    def postorder(self, root: "Node") -> List[int]:
        res = []

        def visit(node: "Node") -> None:
            if not node:
                return
            for child in node.children:
                visit(child)  # every subtree first, left to right
            res.append(node.val)  # then the node

        visit(root)
        return res
