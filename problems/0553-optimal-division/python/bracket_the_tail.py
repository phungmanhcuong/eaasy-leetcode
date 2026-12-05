class Solution:
    def optimalDivision(self, nums: List[int]) -> str:
        parts = [str(x) for x in nums]
        if len(parts) <= 2:
            return "/".join(parts)  # one or two numbers: parentheses would be redundant
        return parts[0] + "/(" + "/".join(parts[1:]) + ")"
