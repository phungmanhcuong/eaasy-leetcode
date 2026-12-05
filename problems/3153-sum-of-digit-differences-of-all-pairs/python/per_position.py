class Solution:
    def sumDigitDifferences(self, nums: List[int]) -> int:
        n = len(nums)
        total = 0
        for column in zip(*map(str, nums)):  # one digit position at a time
            same = sum(c * (c - 1) // 2 for c in Counter(column).values())  # pairs with the same digit
            total += n * (n - 1) // 2 - same
        return total
