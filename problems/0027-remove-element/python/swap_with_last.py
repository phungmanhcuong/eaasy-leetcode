class Solution:
    def removeElement(self, nums: List[int], val: int) -> int:
        i, n = 0, len(nums)  # nums[:n] is the part still in play
        while i < n:
            if nums[i] == val:
                n -= 1
                nums[i] = nums[n]  # pull in the last element; do not advance: it is not checked yet
            else:
                i += 1
        return n
