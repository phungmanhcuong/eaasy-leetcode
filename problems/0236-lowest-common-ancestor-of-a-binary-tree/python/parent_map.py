class Solution:
    def lowestCommonAncestor(self, root: "TreeNode", p: "TreeNode", q: "TreeNode") -> "TreeNode":
        parent = {root: None}
        stack = [root]
        while p not in parent or q not in parent:  # walk until both targets have been reached
            node = stack.pop()
            for child in (node.left, node.right):
                if child:
                    parent[child] = node
                    stack.append(child)
        ancestors = set()
        node = p
        while node:
            ancestors.add(node)  # p and all its ancestors
            node = parent[node]
        node = q
        while node not in ancestors:
            node = parent[node]  # climb from q until the chain of p is met
        return node
