class Solution:
    def waysToMakeFair(self, nums: List[int]) -> int:
        right = [sum(nums[0::2]), sum(nums[1::2])]  # sums after i, by current index parity (even, odd)
        left = [0, 0]
        ways = 0
        for i, x in enumerate(nums):
            right[i % 2] -= x  # nums[i] is removed, not on either side
            # after removal, the elements to the right shift by one: their parity swaps
            if left[0] + right[1] == left[1] + right[0]:
                ways += 1
            left[i % 2] += x
        return ways
