class Solution:
    def validSequence(self, word1: str, word2: str) -> List[int]:
        n, m = len(word1), len(word2)
        tail = [0] * (n + 1)  # tail[i]: how many of word2's last letters fit, exactly, into word1[i:]
        j = m - 1
        for i in range(n - 1, -1, -1):
            if j >= 0 and word1[i] == word2[j]:
                j -= 1
            tail[i] = m - 1 - j
        res = []
        used_mismatch = False
        for i, c in enumerate(word1):
            if len(res) == m:
                break
            j = len(res)
            if c == word2[j]:
                res.append(i)  # a match: take the earliest index
            elif not used_mismatch and tail[i + 1] >= m - j - 1:
                res.append(i)  # spend the one mismatch: the rest still fits exactly
                used_mismatch = True
        return res if len(res) == m else []
