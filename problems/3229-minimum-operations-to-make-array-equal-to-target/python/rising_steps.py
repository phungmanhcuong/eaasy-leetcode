class Solution:
    def minimumOperations(self, nums: List[int], target: List[int]) -> int:
        ops = prev = 0  # prev: the difference at the previous index
        for a, b in zip(nums, target):
            d = b - a
            if d > 0 and prev > 0:
                ops += max(0, d - prev)  # ranges going up can continue; only the extra is new
            elif d < 0 and prev < 0:
                ops += max(0, prev - d)  # the same for ranges going down
            else:
                ops += abs(d)  # the sign changed: all new ranges
            prev = d
        return ops
