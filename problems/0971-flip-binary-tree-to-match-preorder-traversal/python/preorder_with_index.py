class Solution:
    def flipMatchVoyage(self, root: Optional[TreeNode], voyage: List[int]) -> List[int]:
        flipped = []
        index = 0
        stack = [root]  # nodes still to visit, the next one on top
        while stack:
            node = stack.pop()
            if not node:
                continue
            if node.val != voyage[index]:
                return [-1]  # this node must be the next value of the voyage
            index += 1
            if node.left and node.left.val != voyage[index]:
                flipped.append(node.val)  # the left child cannot come next: visit the right one first
                stack.append(node.left)
                stack.append(node.right)
            else:
                stack.append(node.right)
                stack.append(node.left)
        return flipped
