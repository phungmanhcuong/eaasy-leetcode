class Solution:
    def distanceK(self, root: TreeNode, target: TreeNode, k: int) -> List[int]:
        res = []

        def collect(node: Optional[TreeNode], depth: int) -> None:
            """Adds every node exactly `depth` edges below `node` (node itself for depth 0)."""
            if not node or depth < 0:
                return
            if depth == 0:
                res.append(node.val)
                return
            collect(node.left, depth - 1)
            collect(node.right, depth - 1)

        def locate(node: Optional[TreeNode]) -> int:
            """Distance from node to the target if the target is in node's subtree, otherwise -1."""
            if not node:
                return -1
            if node is target:
                collect(node, k)  # everything below the target
                return 0
            for near, far in ((node.left, node.right), (node.right, node.left)):
                d = locate(near)
                if d >= 0:  # the target is on this side, d + 1 edges away
                    if d + 1 == k:
                        res.append(node.val)
                    else:
                        collect(far, k - d - 2)  # go over this node into the other subtree
                    return d + 1
            return -1

        locate(root)
        return res
