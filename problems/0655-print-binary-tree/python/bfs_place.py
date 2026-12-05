class Solution:
    def printTree(self, root: Optional[TreeNode]) -> List[List[str]]:
        # pass 1: the height, level by level
        height = -1
        level = [root]
        while level:
            height += 1
            level = [child for node in level for child in (node.left, node.right) if child]
        cols = (1 << (height + 1)) - 1
        grid = [[""] * cols for _ in range(height + 1)]
        # pass 2: place the nodes, carrying each one's row and column
        queue = deque([(root, 0, (cols - 1) // 2)])
        while queue:
            node, row, col = queue.popleft()
            grid[row][col] = str(node.val)
            if row == height:
                continue
            offset = 1 << (height - row - 1)
            if node.left:
                queue.append((node.left, row + 1, col - offset))
            if node.right:
                queue.append((node.right, row + 1, col + offset))
        return grid
