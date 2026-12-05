class Solution:
    def getLargestOutlier(self, nums: List[int]) -> int:
        count = Counter(nums)
        total = sum(nums)
        best = -inf
        for x in nums:  # try x as the outlier
            rest = total - x
            if rest % 2:
                continue
            s = rest // 2  # the "sum" number would have to be this
            if count[s] >= (2 if s == x else 1):  # it must be a different index from x
                best = max(best, x)
        return best
