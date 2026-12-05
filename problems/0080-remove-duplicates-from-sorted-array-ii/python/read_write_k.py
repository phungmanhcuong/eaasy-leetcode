class Solution:
    def removeDuplicates(self, nums: List[int]) -> int:
        write = 0  # nums[:write] is the result so far
        for x in nums:
            # x would be a third copy exactly when the result already ends with two of it
            if write < 2 or nums[write - 2] != x:
                nums[write] = x
                write += 1
        return write
