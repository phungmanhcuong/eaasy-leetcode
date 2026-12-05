class Solution:
    def maxAlternatingSum(self, nums: List[int]) -> int:
        add_next, sub_next = 0, -inf  # best sums whose next chosen number is added / subtracted
        for x in nums:
            add_next, sub_next = max(add_next, sub_next - x), max(sub_next, add_next + x)
        return max(add_next, sub_next)
