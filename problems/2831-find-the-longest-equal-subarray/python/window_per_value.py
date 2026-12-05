class Solution:
    def longestEqualSubarray(self, nums: List[int], k: int) -> int:
        where = defaultdict(list)  # value -> indexes where it appears
        for i, v in enumerate(nums):
            where[v].append(i)
        best = 0
        for idx in where.values():
            l = 0
            for r in range(len(idx)):
                # other numbers between copies l and r = their span minus the copies themselves
                while idx[r] - idx[l] + 1 - (r - l + 1) > k:
                    l += 1
                best = max(best, r - l + 1)
        return best
