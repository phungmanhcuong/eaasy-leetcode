class Solution:
    def combinationSum4(self, nums: List[int], target: int) -> int:
        @cache
        def ways(t: int) -> int:
            if t == 0:
                return 1  # the empty sequence
            return sum(ways(t - x) for x in nums if x <= t)  # choose x as the first number

        return ways(target)
