class Solution:
    def postorderTraversal(self, root: Optional[TreeNode]) -> List[int]:
        res = []
        stack = []
        node = root
        last = None  # the node recorded most recently
        while node or stack:
            while node:  # go left as far as possible
                stack.append(node)
                node = node.left
            top = stack[-1]
            if top.right and top.right is not last:
                node = top.right  # the right subtree has not been done yet: do it first
            else:
                res.append(top.val)  # both subtrees are done
                last = stack.pop()
        return res
