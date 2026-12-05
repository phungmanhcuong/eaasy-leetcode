class Solution:
    def maxSubstringLength(self, s: str, k: int) -> bool:
        if k == 0:
            return True
        first, last = {}, {}
        for i, c in enumerate(s):
            first.setdefault(c, i)
            last[c] = i
        spans = []
        for c, start in first.items():
            end, i, ok = last[c], start, True
            while i <= end:
                if first[s[i]] < start:
                    ok = False  # a letter inside also appears before the start
                    break
                end = max(end, last[s[i]])  # stretch to cover all its copies
                i += 1
            if ok and not (start == 0 and end == len(s) - 1):  # not the whole string
                spans.append((end, start))
        count, last_end = 0, -1
        for end, start in sorted(spans):  # earliest end first
            if start > last_end:
                count += 1
                last_end = end
        return count >= k
