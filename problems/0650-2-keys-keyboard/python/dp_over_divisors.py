class Solution:
    def minSteps(self, n: int) -> int:
        steps = [0] * (n + 1)  # steps[i]: fewest operations to have exactly i characters
        for i in range(2, n + 1):
            steps[i] = i  # copy the single 'A' once, then paste i - 1 times
            d = 2
            while d * d <= i:
                if i % d == 0:
                    # reach d characters, copy, paste (i // d - 1) times; or the same with i // d
                    steps[i] = min(steps[i], steps[d] + i // d, steps[i // d] + d)
                d += 1
        return steps[n]
