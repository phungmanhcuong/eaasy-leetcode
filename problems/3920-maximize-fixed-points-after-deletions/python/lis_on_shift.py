class Solution:
    def maxFixedPoints(self, nums: List[int]) -> int:
        items = sorted((i - v, v) for i, v in enumerate(nums) if v <= i)  # (shift, value); enough elements before it to delete
        tails = []  # smallest last value of a chain of each length
        for _, v in items:
            j = bisect_left(tails, v)  # values must strictly increase
            if j == len(tails):
                tails.append(v)
            else:
                tails[j] = v
        return len(tails)
