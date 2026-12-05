class Solution:
    def minimumTimeToInitialState(self, word: str, k: int) -> int:
        n = len(word)
        z = [0] * n  # z[i]: length of the longest common prefix of word and word[i:]
        l = r = 0
        for i in range(1, n):
            if i < r:
                z[i] = min(r - i, z[i - l])  # reuse what we already know
            while i + z[i] < n and word[z[i]] == word[i + z[i]]:
                z[i] += 1
            if i + z[i] > r:
                l, r = i, i + z[i]
        t = 1
        while t * k < n and z[t * k] < n - t * k:
            t += 1  # the rest is not a full prefix yet
        return t
