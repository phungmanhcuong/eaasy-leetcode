class Solution:
    def recoverTree(self, root: Optional[TreeNode]) -> None:
        first = second = None  # the two misplaced nodes: the larger (seen first in inorder) and the smaller
        prev = None
        stack = []
        node = root
        while node or stack:
            while node:
                stack.append(node)
                node = node.left
            node = stack.pop()
            if prev and prev.val > node.val:  # the sorted order drops here
                if not first:
                    first = prev  # first drop: its left element is misplaced
                second = node  # the latest drop's right element (overwritten if a second drop comes)
            prev = node
            node = node.right
        first.val, second.val = second.val, first.val
