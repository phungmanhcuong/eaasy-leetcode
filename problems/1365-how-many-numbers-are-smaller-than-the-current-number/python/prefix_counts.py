class Solution:
    def smallerNumbersThanCurrent(self, nums: List[int]) -> List[int]:
        count = [0] * 101
        for x in nums:
            count[x] += 1
        smaller = [0] * 101  # smaller[v]: how many values are below v
        for v in range(1, 101):
            smaller[v] = smaller[v - 1] + count[v - 1]
        return [smaller[x] for x in nums]
