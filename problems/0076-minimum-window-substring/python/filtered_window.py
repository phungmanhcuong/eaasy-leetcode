class Solution:
    def minWindow(self, s: str, t: str) -> str:
        need = Counter(t)
        # only positions whose letter occurs in t can be the ends of a best window
        pos = [i for i, c in enumerate(s) if c in need]
        have = Counter()
        satisfied = 0  # distinct letters whose required count is reached
        best_start, best_len = 0, inf
        left = 0
        for right in range(len(pos)):
            c = s[pos[right]]
            have[c] += 1
            if have[c] == need[c]:
                satisfied += 1
            while satisfied == len(need):
                start = pos[left]
                length = pos[right] - start + 1
                if length < best_len:
                    best_start, best_len = start, length
                out = s[start]
                have[out] -= 1
                if have[out] < need[out]:
                    satisfied -= 1
                left += 1
        return "" if best_len == inf else s[best_start:best_start + best_len]
