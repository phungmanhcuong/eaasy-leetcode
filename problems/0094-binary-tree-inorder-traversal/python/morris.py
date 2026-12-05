class Solution:
    def inorderTraversal(self, root: Optional[TreeNode]) -> List[int]:
        res = []
        node = root
        while node:
            if not node.left:
                res.append(node.val)
                node = node.right
                continue
            # the node visited just before `node`: the rightmost node of its left subtree
            pred = node.left
            while pred.right and pred.right is not node:
                pred = pred.right
            if not pred.right:
                pred.right = node  # first visit: leave a thread back to node, then go left
                node = node.left
            else:
                pred.right = None  # second visit: the left side is done, remove the thread
                res.append(node.val)
                node = node.right
        return res
