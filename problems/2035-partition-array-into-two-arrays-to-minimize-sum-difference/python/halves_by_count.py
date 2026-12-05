class Solution:
    def minimumDifference(self, nums: List[int]) -> int:
        n = len(nums) // 2
        total = sum(nums)

        def sums(part: List[int]) -> List[List[int]]:
            """sums(part)[k]: every sum of k elements of part."""
            res = [[] for _ in range(len(part) + 1)]
            for k in range(len(part) + 1):
                res[k] = [sum(c) for c in combinations(part, k)]
            return res

        left, right = sums(nums[:n]), [sorted(s) for s in sums(nums[n:])]
        best = inf
        for k in range(n + 1):
            r = right[n - k]  # the other n - k elements of the first group
            for a in left[k]:
                i = bisect_left(r, total / 2 - a)  # the group sum a + b should be near total / 2
                for j in (i - 1, i):
                    if 0 <= j < len(r):
                        best = min(best, abs(total - 2 * (a + r[j])))
        return best
