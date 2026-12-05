class Solution:
    def minimumIndex(self, nums: List[int]) -> int:
        dom, total = Counter(nums).most_common(1)[0]  # the value that is more than half of the array
        n = len(nums)
        left = 0
        for i in range(n - 1):
            left += nums[i] == dom
            if 2 * left > i + 1 and 2 * (total - left) > n - i - 1:  # dominant on both sides
                return i
        return -1
