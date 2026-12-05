class Solution:
    def limitOccurrences(self, nums: List[int], k: int) -> List[int]:
        length = 0  # nums[:length] is the answer so far (written in place)
        for x in nums:
            if length < k or nums[length - k] != x:  # fewer than k copies of x kept
                nums[length] = x
                length += 1
        return nums[:length]
