class Solution:
    def reachNumber(self, target: int) -> int:
        t = abs(target)  # the problem is symmetric
        total = k = 0
        while total < t or (total - t) % 2:
            k += 1
            total += k
        return k
