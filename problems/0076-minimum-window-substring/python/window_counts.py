class Solution:
    def minWindow(self, s: str, t: str) -> str:
        need = Counter(t)  # need[c] > 0: the window still lacks that many copies of c
        missing = len(t)  # total number of letters still lacking
        best_start, best_len = 0, inf
        left = 0
        for right, c in enumerate(s):
            if need[c] > 0:
                missing -= 1  # this letter was really needed
            need[c] -= 1
            while missing == 0:  # the window covers t: record it and try to shrink
                if right - left + 1 < best_len:
                    best_start, best_len = left, right - left + 1
                out = s[left]
                need[out] += 1
                if need[out] > 0:
                    missing += 1  # the letter that left was needed: the window no longer covers t
                left += 1
        return "" if best_len == inf else s[best_start:best_start + best_len]
