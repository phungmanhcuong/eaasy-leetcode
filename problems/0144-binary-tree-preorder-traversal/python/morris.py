class Solution:
    def preorderTraversal(self, root: Optional[TreeNode]) -> List[int]:
        res = []
        node = root
        while node:
            if not node.left:
                res.append(node.val)
                node = node.right
                continue
            pred = node.left  # rightmost node of the left subtree
            while pred.right and pred.right is not node:
                pred = pred.right
            if not pred.right:
                res.append(node.val)  # first visit: record BEFORE going left (inorder records on the second visit)
                pred.right = node
                node = node.left
            else:
                pred.right = None  # second visit: remove the thread, go right
                node = node.right
        return res
