class Solution:
    def earliestSecondToMarkIndices(self, nums: List[int], changeIndices: List[int]) -> int:
        n, m = len(nums), len(changeIndices)
        first = {}  # first second (0-based) each index appears
        for s, c in enumerate(changeIndices):
            first.setdefault(c - 1, s)
        total = sum(nums) + n  # count-down steps plus one mark per index, without "set to 0"

        def can_finish(t: int) -> bool:
            chosen = []  # values of indices we "set to 0"
            saved = spare = 0  # saved: count-down steps avoided; spare: seconds after the current one
            for s in range(t - 1, -1, -1):
                i = changeIndices[s] - 1
                if nums[i] == 0 or first[i] != s:
                    spare += 1  # not a useful "set to 0" second
                    continue
                heapq.heappush(chosen, nums[i])  # use this second to set index i to 0
                saved += nums[i]
                if len(chosen) > spare:  # not enough later seconds to mark all of them
                    saved -= heapq.heappop(chosen)  # give up the one that saves the least
                    spare += 1  # its second becomes spare again
            return spare >= total - saved

        lo, hi = 1, m + 1  # m + 1 means "never"
        while lo < hi:
            mid = (lo + hi) // 2
            if can_finish(mid):
                hi = mid
            else:
                lo = mid + 1
        return -1 if lo > m else lo
