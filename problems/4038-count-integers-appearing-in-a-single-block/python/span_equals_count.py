class Solution:
    def countSpecialIntegers(self, nums: List[int]) -> int:
        first, last, count = {}, {}, Counter(nums)
        for i, v in enumerate(nums):
            first.setdefault(v, i)
            last[v] = i
        return sum(1 for v in count if last[v] - first[v] + 1 == count[v])  # no other value inside its span
