class Solution:
    def maxAlternatingSum(self, nums: List[int], k: int) -> int:
        V = 100_001
        low_tree = [0] * (V + 1)  # max down[j] by value, asked for values below x
        high_tree = [0] * (V + 1)  # max up[j] by reversed value, asked for values above x

        def update(t, i, v):
            while i <= V:
                if t[i] < v:
                    t[i] = v
                i += i & -i

        def query(t, i):  # max over positions 1 .. i (0 if none)
            r = 0
            while i > 0:
                if t[i] > r:
                    r = t[i]
                i -= i & -i
            return r

        n = len(nums)
        up, down = [0] * n, [0] * n  # best sums ending at i after a step up / down (or i alone)
        best = 0
        for i, x in enumerate(nums):
            j = i - k
            if j >= 0:  # j is now far enough back to come before i
                update(low_tree, nums[j], down[j])
                update(high_tree, V - nums[j], up[j])
            up[i] = x + query(low_tree, x - 1)  # after a smaller number that ended with a step down
            down[i] = x + query(high_tree, V - x - 1)  # after a larger number that ended with a step up
            best = max(best, up[i], down[i])
        return best
