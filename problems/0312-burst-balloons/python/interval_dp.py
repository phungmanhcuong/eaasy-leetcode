class Solution:
    def maxCoins(self, nums: List[int]) -> int:
        a = [1] + nums + [1]  # the balloons with a virtual balloon of value 1 at each end
        n = len(a)
        # best[l][r]: most coins from bursting every balloon strictly between l and r (l and r still standing)
        best = [[0] * n for _ in range(n)]
        for length in range(2, n):  # length = r - l
            for l in range(n - length):
                r = l + length
                al_ar = a[l] * a[r]
                row_l = best[l]
                top = 0
                for k in range(l + 1, r):  # k is the LAST balloon burst between l and r
                    coins = row_l[k] + al_ar * a[k] + best[k][r]
                    if coins > top:
                        top = coins
                row_l[r] = top
        return best[0][n - 1]
