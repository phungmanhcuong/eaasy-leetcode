class Solution:
    def delNodes(self, root: Optional[TreeNode], to_delete: List[int]) -> List[TreeNode]:
        doomed = set(to_delete)
        forest = [] if root.val in doomed else [root]
        stack = [root]
        while stack:
            node = stack.pop()
            deleted = node.val in doomed
            left, right = node.left, node.right
            for child in (left, right):
                if child:
                    stack.append(child)
                    if deleted and child.val not in doomed:
                        forest.append(child)  # it loses its parent: a new root
            # cut the links: away from a deleted node, and towards deleted children
            if deleted or (left and left.val in doomed):
                node.left = None
            if deleted or (right and right.val in doomed):
                node.right = None
        return forest
