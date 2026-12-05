class Solution:
    def minimumCost(self, nums: List[int], cost: List[int], k: int) -> int:
        n = len(nums)
        pn = [0, *accumulate(nums)]  # prefix sums of nums
        pc = [0, *accumulate(cost)]  # prefix sums of cost
        best = [0] + [inf] * n  # best[r]: least cost to split the first r numbers
        for r in range(1, n + 1):
            best[r] = min(best[l] + pn[r] * (pc[r] - pc[l]) + k * (pc[n] - pc[l])  # k part: everything from l on
                          for l in range(r))
        return best[n]
