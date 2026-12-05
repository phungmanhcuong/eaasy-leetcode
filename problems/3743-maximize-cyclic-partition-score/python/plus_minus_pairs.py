class Solution:
    def maximumScore(self, nums: List[int], k: int) -> int:
        n = len(nums)
        top = nums.index(max(nums))  # index of the largest number

        def straight(a) -> int:
            """Best total of up to k non-overlapping (plus one, minus one) pairs, in order."""
            free = [0] + [-inf] * k  # free[j]: j pairs done, nothing open
            plus = [-inf] * (k + 1)  # a plus taken, waiting for its minus
            minus = [-inf] * (k + 1)  # a minus taken, waiting for its plus
            for x in a:
                before = free[:]  # a number may close a pair or open one, not both
                for j in range(k - 1, -1, -1):
                    free[j + 1] = max(free[j + 1], plus[j] - x, minus[j] + x)  # close the open pair
                for j in range(k):
                    plus[j] = max(plus[j], before[j] + x)  # open with a plus
                    minus[j] = max(minus[j], before[j] - x)  # open with a minus
            return max(free)

        return max(straight(nums[s:] + nums[:s]) for s in (top, (top + 1) % n))  # cut before or after the max
