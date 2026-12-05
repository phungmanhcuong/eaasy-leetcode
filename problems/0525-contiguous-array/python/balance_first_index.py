class Solution:
    def findMaxLength(self, nums: List[int]) -> int:
        first_index = {0: 0}  # balance -> earliest prefix length where it occurred (0: the empty prefix)
        balance = 0  # (number of ones) - (number of zeros) so far
        best = 0
        for i, x in enumerate(nums):
            balance += 1 if x == 1 else -1
            first = first_index.setdefault(balance, i + 1)
            best = max(best, i + 1 - first)  # between the two prefixes ones and zeros cancel
        return best
