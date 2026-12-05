class Solution:
    def kLengthApart(self, nums: List[int], k: int) -> bool:
        last = -k - 1  # as if a 1 were far enough to the left
        for i, x in enumerate(nums):
            if x == 1:
                if i - last - 1 < k:
                    return False  # fewer than k zeros between this 1 and the previous one
                last = i
        return True
