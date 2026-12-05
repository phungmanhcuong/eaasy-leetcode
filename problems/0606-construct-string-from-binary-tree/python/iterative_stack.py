class Solution:
    def tree2str(self, root: Optional[TreeNode]) -> str:
        parts = []
        stack = [root]
        opened = set()  # ids of nodes whose text has been started
        while stack:
            node = stack[-1]
            if id(node) in opened:
                stack.pop()  # second visit: everything below is written, close the bracket
                parts.append(")")
                continue
            opened.add(id(node))
            parts.append(f"({node.val}")
            if not node.left and node.right:
                parts.append("()")  # the missing left child must be shown
            if node.right:
                stack.append(node.right)
            if node.left:
                stack.append(node.left)  # on top: written first
        return "".join(parts)[1:-1]  # the root is written without its own brackets
