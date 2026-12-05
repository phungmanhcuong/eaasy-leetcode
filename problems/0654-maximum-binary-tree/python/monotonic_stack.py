class Solution:
    def constructMaximumBinaryTree(self, nums: List[int]) -> Optional[TreeNode]:
        stack = []  # values decrease from bottom to top
        for x in nums:
            node = TreeNode(x)
            while stack and stack[-1].val < x:
                node.left = stack.pop()  # the last (largest) smaller element popped ends up as the left child
            if stack:
                stack[-1].right = node  # x lies to the right of a larger element: its right child (for now)
            stack.append(node)
        return stack[0]  # the bottom of the stack is the maximum
