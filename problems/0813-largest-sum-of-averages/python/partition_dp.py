class Solution:
    def largestSumOfAverages(self, nums: List[int], k: int) -> float:
        n = len(nums)
        prefix = list(accumulate(nums, initial=0))
        # best[i]: best score of nums[:i] with the number of groups allowed so far (one group at first)
        best = [0.0] + [prefix[i] / i for i in range(1, n + 1)]
        for groups in range(2, k + 1):
            for i in range(n, groups - 1, -1):  # downwards: best[j] for j < i is still the previous round
                for j in range(groups - 1, i):  # the last group is nums[j:i]
                    candidate = best[j] + (prefix[i] - prefix[j]) / (i - j)
                    if candidate > best[i]:
                        best[i] = candidate
        return best[n]
