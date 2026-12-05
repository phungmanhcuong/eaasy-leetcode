class Solution:
    def maxTotal(self, nums: List[int], s: str) -> int:
        open_, held = (-inf, nums[0]) if s[0] == "1" else (0, -inf)  # index i not covered / covered by its own token
        for i in range(1, len(nums)):
            if s[i] == "1":
                open_, held = max(open_ + nums[i - 1], held), max(open_, held) + nums[i]  # step left, or stay
            else:
                open_, held = max(open_, held), -inf
        return max(open_, held)
