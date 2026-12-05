class Solution:
    def postorder(self, root: "Node") -> List[int]:
        res = []
        stack = [root] if root else []
        while stack:
            node = stack.pop()
            res.append(node.val)  # order produced: node, then its children from right to left
            stack.extend(node.children)  # in order: the last child is popped first
        return res[::-1]  # reversed, this is children left to right, then the node
