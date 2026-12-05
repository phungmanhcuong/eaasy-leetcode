class Solution:
    def waysToReachStair(self, k: int) -> int:
        total = 0
        for j in range(32):  # j up-jumps
            downs = 1 + (2 ** j - 1) - k  # down-steps needed to end on k (we start on stair 1)
            if 0 <= downs <= j + 1:
                total += comb(j + 1, downs)  # no two downs in a row: one per gap at most
        return total
