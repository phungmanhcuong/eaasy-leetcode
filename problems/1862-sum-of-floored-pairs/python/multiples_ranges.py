class Solution:
    def sumOfFlooredPairs(self, nums: List[int]) -> int:
        top = max(nums)
        count = [0] * (top + 1)
        for x in nums:
            count[x] += 1
        prefix = list(accumulate(count))  # prefix[v]: how many numbers are <= v
        total = 0
        for x in range(1, top + 1):
            if count[x]:
                for lo in range(x, top + 1, x):  # numbers y with floor(y / x) = lo / x
                    hi = min(lo + x - 1, top)
                    total += count[x] * (lo // x) * (prefix[hi] - prefix[lo - 1])
        return total % 1_000_000_007
