class Solution:
    def arrayNesting(self, nums: List[int]) -> int:
        a = nums[:]  # the marking destroys the array: work on a copy
        best = 0
        for start in range(len(a)):
            length = 0
            i = start
            while a[i] >= 0:
                a[i], i = -1, a[i]  # mark as visited and move on
                length += 1
            best = max(best, length)
        return best
