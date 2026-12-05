class Solution:
    def largestSumOfAverages(self, nums: List[int], k: int) -> float:
        n = len(nums)
        prefix = list(accumulate(nums, initial=0))

        @cache
        def solve(start: int, groups: int) -> float:
            """Best score of nums[start:] using at most `groups` groups."""
            whole = (prefix[n] - prefix[start]) / (n - start)
            if groups == 1:
                return whole
            best = whole  # use fewer groups than allowed
            for end in range(start + 1, n):  # the first group is nums[start:end]
                best = max(best, (prefix[end] - prefix[start]) / (end - start) + solve(end, groups - 1))
            return best

        return solve(0, k)
