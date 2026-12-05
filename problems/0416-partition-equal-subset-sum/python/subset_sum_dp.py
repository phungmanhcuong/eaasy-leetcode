class Solution:
    def canPartition(self, nums: List[int]) -> bool:
        total = sum(nums)
        if total % 2:
            return False  # two equal halves need an even total
        target = total // 2
        reachable = [True] + [False] * target  # reachable[t]: some subset of the numbers seen sums to t
        for x in nums:
            for t in range(target, x - 1, -1):  # downwards: each number is used at most once
                if reachable[t - x]:
                    reachable[t] = True
            if reachable[target]:
                return True
        return False
