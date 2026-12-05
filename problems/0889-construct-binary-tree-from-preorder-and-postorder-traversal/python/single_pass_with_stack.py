class Solution:
    def constructFromPrePost(self, preorder: List[int], postorder: List[int]) -> Optional[TreeNode]:
        root = TreeNode(preorder[0])
        stack = [root]  # the path from the root to the node being built
        post = 0  # next postorder value waiting to be completed
        for value in preorder[1:]:
            node = TreeNode(value)
            while stack[-1].val == postorder[post]:
                stack.pop()  # that subtree is complete: postorder lists a node after all its descendants
                post += 1
            parent = stack[-1]
            if not parent.left:
                parent.left = node
            else:
                parent.right = node
            stack.append(node)
        return root
