class Solution:
    def bstFromPreorder(self, preorder: List[int]) -> Optional[TreeNode]:
        root = TreeNode(preorder[0])
        stack = [root]  # nodes whose right child is still open, values decreasing
        for value in preorder[1:]:
            node = TreeNode(value)
            if value < stack[-1].val:
                stack[-1].left = node  # smaller than the last node: its left child
            else:
                parent = stack.pop()
                while stack and stack[-1].val < value:
                    parent = stack.pop()  # the last ancestor smaller than the value
                parent.right = node
            stack.append(node)
        return root
