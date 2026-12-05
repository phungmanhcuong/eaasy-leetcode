class Solution:
    def removeDuplicates(self, nums: List[int]) -> int:
        return self.keep_at_most(nums, 1)

    def keep_at_most(self, nums: List[int], k: int) -> int:
        """Keeps at most k copies of each value of a sorted list; returns the new length."""
        write = 0
        for x in nums:
            # x is a (k+1)-th copy exactly when the value k places back in the result equals x
            if write < k or nums[write - k] != x:
                nums[write] = x
                write += 1
        return write
