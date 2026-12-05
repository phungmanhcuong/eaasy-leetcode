class Solution:
    def maxValue(self, nums: List[int]) -> int:
        base = sum(x if i % 2 == 0 else -x for i, x in enumerate(nums))
        # gain(l, r) = (Q[r] - Q[l]) + nums[l] * (s(r) - s(l)), with Q[i] = sum of -2 * s(t) * nums[t] for t <= i
        best_if_even = best_if_odd = -inf  # best -Q[l] + nums[l] * (s(r) - s(l)) for each sign s(r)
        q, best_gain = 0, 0  # doing nothing gains 0
        for i, x in enumerate(nums):
            s = 1 if i % 2 == 0 else -1
            q += -2 * s * x
            if i > 0:  # i as the right end r
                best_gain = max(best_gain, q + (best_if_even if s == 1 else best_if_odd))
            best_if_even = max(best_if_even, -q + x * (1 - s))  # i as a left end l
            best_if_odd = max(best_if_odd, -q + x * (-1 - s))
        return base + best_gain
