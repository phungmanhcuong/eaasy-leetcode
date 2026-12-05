class Solution:
    def numberOfArithmeticSlices(self, nums: List[int]) -> int:
        # weak[i][d]: number of subsequences of length >= 2 that end at index i with common difference d
        weak = [defaultdict(int) for _ in nums]
        total = 0
        for i, x in enumerate(nums):
            here = weak[i]
            for j in range(i):
                d = x - nums[j]
                ending_at_j = weak[j].get(d, 0)
                # each of those has length >= 2; with x appended it has length >= 3: a real answer
                total += ending_at_j
                # new weak sequences ending at i: all of those extended, plus the pair (j, i) itself
                here[d] += ending_at_j + 1
        return total
