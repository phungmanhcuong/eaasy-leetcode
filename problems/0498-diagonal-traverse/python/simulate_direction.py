class Solution:
    def findDiagonalOrder(self, mat: List[List[int]]) -> List[int]:
        m, n = len(mat), len(mat[0])
        res = []
        r = c = 0
        up = True  # moving towards the top-right
        for _ in range(m * n):
            res.append(mat[r][c])
            if up:
                if c == n - 1:  # right border: step down and turn (checked first: the top-right corner)
                    r += 1
                    up = False
                elif r == 0:  # top border: step right and turn
                    c += 1
                    up = False
                else:
                    r -= 1
                    c += 1
            else:
                if r == m - 1:  # bottom border: step right and turn (checked first: the bottom-left corner)
                    c += 1
                    up = True
                elif c == 0:  # left border: step down and turn
                    r += 1
                    up = True
                else:
                    r += 1
                    c -= 1
        return res
