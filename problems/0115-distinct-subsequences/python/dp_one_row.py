class Solution:
    def numDistinct(self, s: str, t: str) -> int:
        n = len(t)
        # ways[j]: number of ways to pick the first j letters of t from the part of s read so far
        ways = [0] * (n + 1)
        ways[0] = 1  # the empty string can be picked in one way: pick nothing
        for c in s:
            for j in range(n, 0, -1):  # right to left, so ways[j - 1] is still the value before c
                if t[j - 1] == c:
                    ways[j] += ways[j - 1]  # use c as the j-th letter of t
        return ways[n]
