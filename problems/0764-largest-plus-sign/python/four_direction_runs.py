class Solution:
    def orderOfLargestPlusSign(self, n: int, mines: List[List[int]]) -> int:
        arm = [[n] * n for _ in range(n)]  # the shortest of the four runs of ones through each cell
        for r, c in mines:
            arm[r][c] = 0
        for i in range(n):
            left = right = up = down = 0
            for j in range(n):
                k = n - 1 - j
                # row i left to right and right to left; column i top to bottom and bottom to top
                left = 0 if arm[i][j] == 0 else left + 1
                if left < arm[i][j]:
                    arm[i][j] = left
                right = 0 if arm[i][k] == 0 else right + 1
                if right < arm[i][k]:
                    arm[i][k] = right
                up = 0 if arm[j][i] == 0 else up + 1
                if up < arm[j][i]:
                    arm[j][i] = up
                down = 0 if arm[k][i] == 0 else down + 1
                if down < arm[k][i]:
                    arm[k][i] = down
        return max(map(max, arm))
