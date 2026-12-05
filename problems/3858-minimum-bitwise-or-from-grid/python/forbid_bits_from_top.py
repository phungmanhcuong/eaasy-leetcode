class Solution:
    def minimumOR(self, grid: List[List[int]]) -> int:
        banned = 0
        for bit in range(16, -1, -1):
            try_ban = banned | (1 << bit)
            if all(any(v & try_ban == 0 for v in row) for row in grid):  # every row can avoid the banned bits
                banned = try_ban  # this bit can stay out of the answer
        return ((1 << 17) - 1) & ~banned  # the bits that could not be avoided
