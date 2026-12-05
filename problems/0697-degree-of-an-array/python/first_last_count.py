class Solution:
    def findShortestSubArray(self, nums: List[int]) -> int:
        count = Counter(nums)
        first, last = {}, {}
        for i, x in enumerate(nums):
            first.setdefault(x, i)
            last[x] = i
        degree = max(count.values())
        # the span holding every copy of x, for the values that reach the degree
        return min(last[x] - first[x] + 1 for x in count if count[x] == degree)
