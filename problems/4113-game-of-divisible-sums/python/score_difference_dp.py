class Solution:
    def maxDifference(self, nums: List[int]) -> int:
        n = len(nums)
        diff = [0] * (n + 2)  # from i on: mover's score minus the other's
        for i in range(n - 1, -1, -1):
            one = nums[i]
            best = one - diff[i + 1] if one % 3 == 0 else one + diff[i + 1]  # a multiple of 3 hands over the turn
            if i + 1 < n:
                two = one + nums[i + 1]
                best = max(best, two - diff[i + 2] if two % 3 == 0 else two + diff[i + 2])
            diff[i] = best
        return diff[0]
