class Solution:
    def numSubarrayBoundedMax(self, nums: List[int], left: int, right: int) -> int:
        def count_max_at_most(bound: int) -> int:
            """Number of subarrays whose every element (hence the maximum) is <= bound."""
            count = run = 0  # run: length of the current run of elements <= bound
            for x in nums:
                run = run + 1 if x <= bound else 0
                count += run  # subarrays ending here
            return count

        return count_max_at_most(right) - count_max_at_most(left - 1)
