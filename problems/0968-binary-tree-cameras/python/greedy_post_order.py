class Solution:
    def minCameraCover(self, root: Optional[TreeNode]) -> int:
        NEEDS_COVER, HAS_CAMERA, COVERED = 0, 1, 2
        cameras = 0
        state = {None: COVERED}  # an absent child asks for nothing
        stack = [(root, False)]
        while stack:  # iterative post-order: the tree can be a chain of 1,000 nodes
            node, children_done = stack.pop()
            if not node:
                continue
            if not children_done:
                stack.append((node, True))
                stack.append((node.left, False))
                stack.append((node.right, False))
                continue
            left, right = state[node.left], state[node.right]
            if left == NEEDS_COVER or right == NEEDS_COVER:
                cameras += 1  # the last chance to cover that child
                state[node] = HAS_CAMERA
            elif left == HAS_CAMERA or right == HAS_CAMERA:
                state[node] = COVERED
            else:
                state[node] = NEEDS_COVER  # leave it to the parent: a camera higher up covers more
        return cameras + (state[root] == NEEDS_COVER)  # nobody above the root can cover it
