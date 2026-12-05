class Solution:
    def recoverFromPreorder(self, traversal: str) -> Optional[TreeNode]:
        path = []  # the nodes from the root down to the last node read
        i, n = 0, len(traversal)
        while i < n:
            depth = 0
            while traversal[i] == "-":
                depth += 1
                i += 1
            start = i
            while i < n and traversal[i].isdigit():
                i += 1
            node = TreeNode(int(traversal[start:i]))
            del path[depth:]  # climb back until the last node of the path is the parent (at depth - 1)
            if path:
                parent = path[-1]
                if not parent.left:
                    parent.left = node  # an only child is the left child
                else:
                    parent.right = node
            path.append(node)
        return path[0]
