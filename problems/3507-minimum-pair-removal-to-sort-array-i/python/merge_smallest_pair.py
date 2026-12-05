class Solution:
    def minimumPairRemoval(self, nums: List[int]) -> int:
        a = list(nums)
        ops = 0
        while any(x > y for x, y in zip(a, a[1:])):
            i = min(range(len(a) - 1), key=lambda t: a[t] + a[t + 1])  # min() keeps the leftmost on ties
            a[i:i + 2] = [a[i] + a[i + 1]]
            ops += 1
        return ops
