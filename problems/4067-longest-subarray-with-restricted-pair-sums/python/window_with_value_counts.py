class Solution:
    def maxSubarray(self, nums: List[int]) -> int:
        count = [0] * 501  # copies of each value in the window

        def breaks(v: int) -> bool:
            """Does the window (which contains v) have a + b = c using v?"""
            for a in range(1, v):  # v as the sum: a + (v - a) = v
                b = v - a
                if count[a] and count[b] and (a != b or count[a] >= 2):
                    return True
            for a in range(1, 501 - v):  # v as a part: v + a = c
                if count[a] and count[a + v] and (a != v or count[v] >= 2):
                    return True
            return False

        best = left = 0
        for right, v in enumerate(nums):
            count[v] += 1
            while breaks(v):  # the new number is part of a bad triple
                count[nums[left]] -= 1
                left += 1
            best = max(best, right - left + 1)
        return best
