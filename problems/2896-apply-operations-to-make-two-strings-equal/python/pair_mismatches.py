class Solution:
    def minOperations(self, s1: str, s2: str, x: int) -> int:
        diff = [i for i, (a, b) in enumerate(zip(s1, s2)) if a != b]  # positions where the strings differ
        if len(diff) % 2:
            return -1  # every operation fixes two positions
        # costs are doubled so that "half of x" stays a whole number
        best = [0] * (len(diff) + 1)  # best[i]: cheapest way to handle the first i positions
        for i in range(1, len(diff) + 1):
            best[i] = best[i - 1] + x  # pair this one with some far position (x per pair = x/2 each)
            if i >= 2:
                best[i] = min(best[i], best[i - 2] + 2 * (diff[i - 1] - diff[i - 2]))  # flip step by step
        return best[-1] // 2
