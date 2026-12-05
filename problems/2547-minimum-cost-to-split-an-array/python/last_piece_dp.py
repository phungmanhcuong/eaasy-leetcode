class Solution:
    def minCost(self, nums: List[int], k: int) -> int:
        n = len(nums)
        best = [0] + [inf] * n  # best[i]: cheapest split of nums[:i]
        for i in range(1, n + 1):
            count = Counter()
            trimmed = 0  # length of the last piece after removing numbers that appear once
            for j in range(i - 1, -1, -1):  # the last piece is nums[j:i]
                count[nums[j]] += 1
                c = count[nums[j]]
                if c == 2:
                    trimmed += 2  # both copies now count
                elif c > 2:
                    trimmed += 1
                best[i] = min(best[i], best[j] + k + trimmed)
        return best[n]
