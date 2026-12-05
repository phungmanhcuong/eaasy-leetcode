class Solution:
    def validPartition(self, nums: List[int]) -> bool:
        n = len(nums)
        ok = [True] + [False] * n  # ok[i]: nums[:i] splits into valid pieces
        for i in range(2, n + 1):
            a, b = nums[i - 1], nums[i - 2]
            if a == b and ok[i - 2]:
                ok[i] = True  # the last piece is two equal numbers
            if i >= 3 and ok[i - 3]:
                c = nums[i - 3]
                if a == b == c or (b == c + 1 and a == b + 1):
                    ok[i] = True  # three equal, or three going up by 1
        return ok[n]
