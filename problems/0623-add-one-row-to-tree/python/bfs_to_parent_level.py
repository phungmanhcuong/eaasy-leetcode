class Solution:
    def addOneRow(self, root: Optional[TreeNode], val: int, depth: int) -> Optional[TreeNode]:
        if depth == 1:
            top = TreeNode(val)
            top.left = root  # the old tree becomes the left subtree of the new root
            return top
        level = [root]
        for _ in range(depth - 2):  # walk down to the level whose children will be replaced
            level = [child for node in level for child in (node.left, node.right) if child]
        for node in level:
            left = TreeNode(val)
            left.left = node.left  # the old left subtree hangs on the left of the new left node
            node.left = left
            right = TreeNode(val)
            right.right = node.right  # the old right subtree hangs on the right of the new right node
            node.right = right
        return root
