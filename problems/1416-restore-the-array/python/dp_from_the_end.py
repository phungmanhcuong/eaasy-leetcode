class Solution:
    def numberOfArrays(self, s: str, k: int) -> int:
        mod = 1_000_000_007
        n = len(s)
        ways = [0] * (n + 1)  # ways[i]: ways to split s[i:]
        ways[n] = 1
        for i in range(n - 1, -1, -1):
            if s[i] == "0":
                continue  # no number may start with 0
            value = 0
            for j in range(i, n):
                value = value * 10 + int(s[j])
                if value > k:
                    break  # longer numbers are only bigger
                ways[i] = (ways[i] + ways[j + 1]) % mod  # first number s[i..j], then split the rest
        return ways[0]
