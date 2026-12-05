class Solution:
    def minStartingIndex(self, s: str, pattern: str) -> int:
        def z_function(t: str) -> List[int]:
            z = [0] * len(t)
            l = r = 0
            for i in range(1, len(t)):
                if i < r:
                    z[i] = min(r - i, z[i - l])
                while i + z[i] < len(t) and t[z[i]] == t[i + z[i]]:
                    z[i] += 1
                if i + z[i] > r:
                    l, r = i, i + z[i]
            return z

        n, m = len(s), len(pattern)
        front = z_function(pattern + "#" + s)  # letters matching from the start of each window
        back = z_function(pattern[::-1] + "#" + s[::-1])  # the same from the end, on reversed strings
        for i in range(n - m + 1):
            f = front[m + 1 + i]
            b = back[m + 1 + (n - (i + m))]  # where this window's end sits in the reversed string
            if f + b >= m - 1:  # everything matches except at most one letter
                return i
        return -1
