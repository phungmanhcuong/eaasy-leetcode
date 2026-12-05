class Solution:
    def judgePoint24(self, cards: List[int]) -> bool:
        def solve(nums: List[Tuple[int, int]]) -> bool:
            """nums: numbers as (numerator, denominator) pairs."""
            if len(nums) == 1:
                p, q = nums[0]
                return p == 24 * q  # p / q = 24 without dividing
            for i in range(len(nums)):
                for j in range(i + 1, len(nums)):
                    (a, b), (c, d) = nums[i], nums[j]
                    rest = [nums[k] for k in range(len(nums)) if k != i and k != j]
                    results = [(a * d + c * b, b * d), (a * d - c * b, b * d), (c * b - a * d, b * d), (a * c, b * d)]
                    if c:
                        results.append((a * d, b * c))  # (a/b) / (c/d)
                    if a:
                        results.append((c * b, d * a))
                    if any(solve(rest + [r]) for r in results):
                        return True
            return False

        return solve([(c, 1) for c in cards])
