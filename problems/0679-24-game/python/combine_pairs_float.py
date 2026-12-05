class Solution:
    def judgePoint24(self, cards: List[int]) -> bool:
        eps = 1e-6

        def solve(nums: List[float]) -> bool:
            if len(nums) == 1:
                return abs(nums[0] - 24) < eps
            for i in range(len(nums)):
                for j in range(i + 1, len(nums)):  # choose the two numbers combined next
                    a, b = nums[i], nums[j]
                    rest = [nums[k] for k in range(len(nums)) if k != i and k != j]
                    results = [a + b, a - b, b - a, a * b]
                    if abs(b) > eps:
                        results.append(a / b)
                    if abs(a) > eps:
                        results.append(b / a)
                    if any(solve(rest + [r]) for r in results):
                        return True
            return False

        return solve([float(c) for c in cards])
