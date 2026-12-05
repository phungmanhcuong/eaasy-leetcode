class Solution:
    def maxValue(self, nums: List[int], k: int) -> int:
        n = len(nums)

        def reachable(order):
            """For each index, the set of ORs that k picks from the numbers seen so far (in this order) can make."""
            res = [None] * n
            can = [set() for _ in range(k + 1)]  # can[j]: ORs reachable with j picks
            can[0].add(0)
            for t, i in enumerate(order):
                for j in range(min(k, t + 1), 0, -1):  # pick nums[i] as one more number
                    can[j] |= {v | nums[i] for v in can[j - 1]}
                res[i] = set(can[k])
            return res

        left = reachable(range(n))  # k picks from nums[0..i]
        right = reachable(range(n - 1, -1, -1))  # k picks from nums[i..]
        best = 0
        for i in range(k - 1, n - k):  # the first part ends at i, the second starts after it
            for a in left[i]:
                for b in right[i + 1]:
                    best = max(best, a ^ b)
        return best
