class Solution:
    def canMerge(self, trees: List[TreeNode]) -> Optional[TreeNode]:
        by_root = {t.val: t for t in trees}  # all root values are different
        leaves = {c.val for t in trees for c in (t.left, t.right) if c}
        tops = [t for t in trees if t.val not in leaves]  # no leaf refers to it: it must be the top
        if len(tops) != 1:
            return None
        root = tops[0]
        del by_root[root.val]
        stack = [(root, -inf, inf)]  # (node, low, high): the node must lie strictly inside
        while stack:
            node, low, high = stack.pop()
            if not low < node.val < high:
                return None
            if not node.left and not node.right and node.val in by_root:
                nxt = by_root.pop(node.val)  # use that tree here
                node.left, node.right = nxt.left, nxt.right
            if node.left:
                stack.append((node.left, low, node.val))
            if node.right:
                stack.append((node.right, node.val, high))
        return None if by_root else root  # every tree must be used
