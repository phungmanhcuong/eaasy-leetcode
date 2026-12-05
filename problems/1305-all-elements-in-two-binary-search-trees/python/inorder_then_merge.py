class Solution:
    def getAllElements(self, root1: Optional[TreeNode], root2: Optional[TreeNode]) -> List[int]:
        def inorder(root: Optional[TreeNode]) -> List[int]:
            """Values of a BST in increasing order (iterative inorder)."""
            out, stack, node = [], [], root
            while node or stack:
                while node:
                    stack.append(node)
                    node = node.left
                node = stack.pop()
                out.append(node.val)
                node = node.right
            return out

        a, b = inorder(root1), inorder(root2)
        res = []
        i = j = 0
        while i < len(a) or j < len(b):
            if j == len(b) or (i < len(a) and a[i] <= b[j]):
                res.append(a[i])  # take the smaller head
                i += 1
            else:
                res.append(b[j])
                j += 1
        return res
