class Solution:
    def maxBalancedSubsequenceSum(self, nums: List[int]) -> int:
        n = len(nums)
        keys = [x - i for i, x in enumerate(nums)]  # the rule: these keys must not go down
        rank_of = {k: r + 1 for r, k in enumerate(sorted(set(keys)))}  # 1-based ranks
        size = len(rank_of)
        tree = [-inf] * (size + 1)  # Fenwick tree: best sum ending at a key up to a given rank
        best = -inf
        for x, k in zip(nums, keys):
            r = rank_of[k]
            before = -inf
            while r > 0:
                before = max(before, tree[r])
                r -= r & -r
            here = x + max(0, before)  # a negative earlier sum is not worth keeping
            best = max(best, here)
            r = rank_of[k]
            while r <= size:
                tree[r] = max(tree[r], here)
                r += r & -r
        return best
