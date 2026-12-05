class Solution:
    def addOneRow(self, root: Optional[TreeNode], val: int, depth: int) -> Optional[TreeNode]:
        if depth == 1:
            top = TreeNode(val)
            top.left = root
            return top

        def insert(node: Optional[TreeNode], current: int) -> None:
            if not node:
                return
            if current == depth - 1:  # the parents of the new row
                left = TreeNode(val)
                left.left = node.left
                node.left = left
                right = TreeNode(val)
                right.right = node.right
                node.right = right
                return  # nothing deeper changes
            insert(node.left, current + 1)
            insert(node.right, current + 1)

        insert(root, 1)
        return root
