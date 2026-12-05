class Solution:
    def smallestRangeII(self, nums: List[int], k: int) -> int:
        a = sorted(nums)
        best = a[-1] - a[0]  # everything moved in the same direction
        for i in range(len(a) - 1):
            # a[0..i] go up by k, a[i+1..] go down by k
            high = max(a[i] + k, a[-1] - k)
            low = min(a[0] + k, a[i + 1] - k)
            best = min(best, high - low)
        return best
