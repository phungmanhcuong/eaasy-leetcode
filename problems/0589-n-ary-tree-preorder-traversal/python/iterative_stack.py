class Solution:
    def preorder(self, root: "Node") -> List[int]:
        res = []
        stack = [root] if root else []
        while stack:
            node = stack.pop()
            res.append(node.val)
            stack.extend(reversed(node.children))  # reversed: the first child must be popped first
        return res
