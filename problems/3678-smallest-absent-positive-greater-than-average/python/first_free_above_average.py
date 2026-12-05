class Solution:
    def smallestAbsent(self, nums: List[int]) -> int:
        present, n, total = set(nums), len(nums), sum(nums)
        x = max(1, total // n + 1)  # the smallest positive number strictly above the average
        while x in present:
            x += 1
        return x
