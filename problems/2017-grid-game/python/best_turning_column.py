class Solution:
    def gridGame(self, grid: List[List[int]]) -> int:
        top_right = sum(grid[0])  # what remains on the top row to the right of the turn
        bottom_left = 0  # what remains on the bottom row to the left of the turn
        best = inf
        for i in range(len(grid[0])):
            top_right -= grid[0][i]  # robot 1 takes the top row up to i, then the bottom row from i
            best = min(best, max(top_right, bottom_left))  # robot 2 takes the better leftover
            bottom_left += grid[1][i]
        return best
