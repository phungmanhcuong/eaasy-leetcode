class Solution:
    def maximumANDSum(self, nums: List[int], numSlots: int) -> int:
        places = 2 * numSlots  # each slot holds two numbers

        @cache
        def best(mask: int) -> int:
            """Best sum for the numbers not yet placed, with these places already filled."""
            i = bin(mask).count("1")  # the next number to place
            if i == len(nums):
                return 0
            return max(best(mask | 1 << p) + (nums[i] & (p // 2 + 1))  # places 2k, 2k + 1 are slot k + 1
                       for p in range(places) if not mask >> p & 1)

        return best(0)
