class Solution:
    def createBinaryTree(self, descriptions: List[List[int]]) -> Optional[TreeNode]:
        nodes = {}  # one node per value
        children = set()
        for parent, child, is_left in descriptions:
            p = nodes.setdefault(parent, TreeNode(parent))
            c = nodes.setdefault(child, TreeNode(child))
            if is_left:
                p.left = c
            else:
                p.right = c
            children.add(child)
        root = next(p for p, _, _ in descriptions if p not in children)  # the root is never anyone's child
        return nodes[root]
