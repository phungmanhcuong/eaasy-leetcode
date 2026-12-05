class Solution:
    def findNumberOfLIS(self, nums: List[int]) -> int:
        n = len(nums)
        length = [1] * n  # longest increasing subsequence ending at i
        count = [1] * n  # how many subsequences of that length end at i
        for i in range(n):
            for j in range(i):
                if nums[j] >= nums[i]:
                    continue
                if length[j] + 1 > length[i]:
                    length[i] = length[j] + 1  # a longer one: its ways replace the old ones
                    count[i] = count[j]
                elif length[j] + 1 == length[i]:
                    count[i] += count[j]  # equally long: the ways add up
        best = max(length)
        return sum(c for l, c in zip(length, count) if l == best)
