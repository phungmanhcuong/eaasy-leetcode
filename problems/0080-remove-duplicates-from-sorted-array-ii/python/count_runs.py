class Solution:
    def removeDuplicates(self, nums: List[int]) -> int:
        write = 0
        run = 0  # length of the current run of equal values in the input
        prev = None
        for x in nums:  # x is read before its cell can be overwritten, so `prev` is the input's previous value
            run = run + 1 if x == prev else 1
            prev = x
            if run <= 2:
                nums[write] = x
                write += 1
        return write
