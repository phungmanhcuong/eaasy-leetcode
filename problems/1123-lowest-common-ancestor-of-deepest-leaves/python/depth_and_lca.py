class Solution:
    def lcaDeepestLeaves(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        # result[node] = (height of the subtree, lowest common ancestor of its deepest leaves)
        result = {None: (0, None)}
        stack = [(root, False)]
        while stack:  # iterative post-order: the tree may be a chain of 1,000 nodes
            node, children_done = stack.pop()
            if not node:
                continue
            if not children_done:
                stack.append((node, True))
                stack.append((node.left, False))
                stack.append((node.right, False))
                continue
            (left_height, left_node), (right_height, right_node) = result[node.left], result[node.right]
            if left_height == right_height:
                result[node] = (left_height + 1, node)  # deepest leaves on both sides: they meet here
            elif left_height > right_height:
                result[node] = (left_height + 1, left_node)  # all deepest leaves are on the left
            else:
                result[node] = (right_height + 1, right_node)
        return result[root][1]
