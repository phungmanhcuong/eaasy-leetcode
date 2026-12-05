class Solution:
    def removeDuplicates(self, nums: List[int]) -> int:
        write = 1  # nums[:write] is the result so far; the first value always stays
        for read in range(1, len(nums)):
            if nums[read] != nums[write - 1]:
                nums[write] = nums[read]
                write += 1
        return write
