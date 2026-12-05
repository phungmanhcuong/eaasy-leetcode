class Solution:
    def canMakeEqual(self, nums: List[int], k: int) -> bool:
        def flips_needed(target: int) -> float:
            """Flips to make every number equal target, or inf if impossible."""
            a = list(nums)
            flips = 0
            for i in range(len(a) - 1):
                if a[i] != target:  # the only way left to fix a[i]
                    a[i], a[i + 1] = -a[i], -a[i + 1]
                    flips += 1
            return flips if a[-1] == target else inf

        return min(flips_needed(1), flips_needed(-1)) <= k
