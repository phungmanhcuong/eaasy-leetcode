class Solution:
    def findErrorNums(self, nums: List[int]) -> List[int]:
        a = nums[:]
        duplicate = -1
        for x in a:
            v = abs(x)  # the value originally stored here
            if a[v - 1] < 0:
                duplicate = v  # its cell was already marked: second occurrence
            else:
                a[v - 1] = -a[v - 1]
        missing = next(i + 1 for i, x in enumerate(a) if x > 0)  # no value pointed at this cell
        return [duplicate, missing]
