class Solution:
    def earliestSecondToMarkIndices(self, nums: List[int], changeIndices: List[int]) -> int:
        n, m = len(nums), len(changeIndices)

        def can_finish(t: int) -> bool:
            """Can every index be marked within the first t seconds?"""
            last = [0] * n  # the last second (1-based) each index can be marked, 0 = never
            for s in range(1, t + 1):
                last[changeIndices[s - 1] - 1] = s
            if 0 in last:
                return False  # some index never comes up
            spare = 0  # seconds saved up for counting down
            for s in range(1, t + 1):
                i = changeIndices[s - 1] - 1
                if last[i] == s:  # last chance to mark index i
                    if spare < nums[i]:
                        return False  # not enough time to count it down to 0
                    spare -= nums[i]
                else:
                    spare += 1
            return True

        lo, hi = 1, m + 1  # m + 1 means "never"
        while lo < hi:
            mid = (lo + hi) // 2
            if can_finish(mid):
                hi = mid
            else:
                lo = mid + 1
        return -1 if lo > m else lo
