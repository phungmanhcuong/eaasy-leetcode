class Solution:
    def deleteString(self, s: str) -> int:
        n = len(s)
        if len(set(s)) == 1:
            return n  # one letter at a time
        most = [0] * (n + 1)  # most[i]: the most operations to delete s[i:]
        nxt = [0] * (n + 1)  # common prefix lengths of s[i+1:] with each s[j:] (the row below)
        for i in range(n - 1, -1, -1):
            cur = [0] * (n + 1)
            for j in range(n - 1, i, -1):
                if s[i] == s[j]:
                    cur[j] = nxt[j + 1] + 1  # common prefix of s[i:] and s[j:]
            most[i] = 1  # delete everything at once
            for length in range(1, (n - i) // 2 + 1):
                if cur[i + length] >= length:  # the first `length` letters repeat right after
                    most[i] = max(most[i], 1 + most[i + length])
            nxt = cur
        return most[0]
