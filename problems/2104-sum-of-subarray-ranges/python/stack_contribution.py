class Solution:
    def subArrayRanges(self, nums: List[int]) -> int:
        def sum_of_extremes(beats) -> int:
            """Sum over all subarrays of their max (beats = >=) or min (beats = <=)."""
            n = len(nums)
            total = 0
            stack = []  # indexes; their values keep getting less extreme
            for i in range(n + 1):
                while stack and (i == n or beats(nums[i], nums[stack[-1]])):
                    mid = stack.pop()  # i is the first index to the right that beats nums[mid]
                    left = stack[-1] if stack else -1  # the nearest index to the left that beats it
                    total += nums[mid] * (mid - left) * (i - mid)  # subarrays where nums[mid] is the extreme
                stack.append(i)
            return total

        return sum_of_extremes(lambda a, b: a >= b) - sum_of_extremes(lambda a, b: a <= b)
