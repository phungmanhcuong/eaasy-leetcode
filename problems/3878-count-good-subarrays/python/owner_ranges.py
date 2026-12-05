class Solution:
    def countGoodSubarrays(self, nums: List[int]) -> int:
        n = len(nums)
        left_stop, right_stop = [-1] * n, [n] * n  # nearest index on each side that i cannot cover
        last_bit, last_same = [-1] * 31, {}
        for i, x in enumerate(nums):
            stop = last_same.get(x, -1)  # an equal number to the left owns those subarrays
            for b in range(31):
                if not x >> b & 1:
                    stop = max(stop, last_bit[b])  # has a bit x lacks
            left_stop[i] = stop
            for b in range(31):
                if x >> b & 1:
                    last_bit[b] = i
            last_same[x] = i
        next_bit = [n] * 31
        for i in range(n - 1, -1, -1):
            x = nums[i]
            right_stop[i] = min([next_bit[b] for b in range(31) if not x >> b & 1] + [n])
            for b in range(31):
                if x >> b & 1:
                    next_bit[b] = i
        return sum((i - left_stop[i]) * (right_stop[i] - i) for i in range(n))  # left ends times right ends
