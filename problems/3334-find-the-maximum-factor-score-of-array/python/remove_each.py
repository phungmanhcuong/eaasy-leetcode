class Solution:
    def maxScore(self, nums: List[int]) -> int:
        best = 0
        for skip in range(-1, len(nums)):  # -1 = remove nothing
            rest = [x for i, x in enumerate(nums) if i != skip]
            if rest:  # an empty array scores 0
                g = reduce(gcd, rest)
                l = reduce(lambda a, b: a * b // gcd(a, b), rest)
                best = max(best, g * l)
        return best
