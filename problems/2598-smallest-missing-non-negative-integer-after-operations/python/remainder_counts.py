class Solution:
    def findSmallestInteger(self, nums: List[int], value: int) -> int:
        count = Counter(x % value for x in nums)  # Python's % is already non-negative
        m = 0
        while count[m % value]:
            count[m % value] -= 1  # one number becomes m
            m += 1
        return m
