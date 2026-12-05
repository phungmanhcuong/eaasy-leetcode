class Solution:
    def triangleType(self, nums: List[int]) -> str:
        a, b, c = sorted(nums)
        if a + b <= c:
            return "none"  # the two short sides cannot reach across
        return {1: "equilateral", 2: "isosceles", 3: "scalene"}[len({a, b, c})]
