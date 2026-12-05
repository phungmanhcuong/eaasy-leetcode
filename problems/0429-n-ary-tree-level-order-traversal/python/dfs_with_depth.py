class Solution:
    def levelOrder(self, root: "Node") -> List[List[int]]:
        res = []

        def visit(node: "Node", depth: int) -> None:
            if not node:
                return
            if depth == len(res):
                res.append([])  # the first node seen at this depth opens its list
            res[depth].append(node.val)
            for child in node.children:
                visit(child, depth + 1)

        visit(root, 0)
        return res
