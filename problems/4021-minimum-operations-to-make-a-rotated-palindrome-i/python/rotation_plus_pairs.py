class Solution:
    def minOperations(self, s: str) -> int:
        n = len(s)
        best = inf
        for r in range(n):  # r left rotations: the string starts at index r
            cost = r
            for i in range(n // 2):
                up = (ord(s[(r + n - 1 - i) % n]) - ord(s[(r + i) % n])) % 26  # raise one letter until it equals the other
                cost += min(up, (26 - up) % 26)  # or raise the other one instead
            best = min(best, cost)
        return best
