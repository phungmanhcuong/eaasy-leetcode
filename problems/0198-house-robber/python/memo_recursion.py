class Solution:
    def rob(self, nums: List[int]) -> int:
        @cache
        def best(i: int) -> int:
            """Best loot from the houses i, i + 1, ..."""
            if i >= len(nums):
                return 0
            return max(best(i + 1), nums[i] + best(i + 2))  # skip house i, or rob it and skip i + 1

        return best(0)
