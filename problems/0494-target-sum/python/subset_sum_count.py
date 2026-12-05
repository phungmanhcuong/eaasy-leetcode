class Solution:
    def findTargetSumWays(self, nums: List[int], target: int) -> int:
        total = sum(nums)
        # P = numbers with '+', N = numbers with '-':  P - N = target and P + N = total  =>  P = (total + target) / 2
        if abs(target) > total or (total + target) % 2:
            return 0
        want = (total + target) // 2
        ways = [1] + [0] * want  # ways[t]: number of subsets of the numbers seen so far with sum t
        for x in nums:
            for t in range(want, x - 1, -1):  # downwards: each number is used at most once
                ways[t] += ways[t - x]
        return ways[want]
