class Solution:
    def recoverTree(self, root: Optional[TreeNode]) -> None:
        first = second = prev = None
        node = root
        while node:
            if node.left:
                pred = node.left
                while pred.right and pred.right is not node:
                    pred = pred.right
                if not pred.right:
                    pred.right = node  # thread back to node, then go left
                    node = node.left
                    continue
                pred.right = None  # the left subtree is done: remove the thread and visit node
            if prev and prev.val > node.val:
                if not first:
                    first = prev
                second = node
            prev = node
            node = node.right
        first.val, second.val = second.val, first.val
