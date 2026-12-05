class Solution:
    def printTree(self, root: Optional[TreeNode]) -> List[List[str]]:
        def height_of(node: Optional[TreeNode]) -> int:
            return -1 if not node else 1 + max(height_of(node.left), height_of(node.right))

        height = height_of(root)  # edges on the longest path from the root
        cols = (1 << (height + 1)) - 1
        grid = [[""] * cols for _ in range(height + 1)]

        def place(node: Optional[TreeNode], row: int, col: int) -> None:
            if not node:
                return
            grid[row][col] = str(node.val)
            if row == height:
                return  # the last row has no children
            offset = 1 << (height - row - 1)  # half of this node's column range, halving on every level
            place(node.left, row + 1, col - offset)
            place(node.right, row + 1, col + offset)

        place(root, 0, (cols - 1) // 2)
        return grid
