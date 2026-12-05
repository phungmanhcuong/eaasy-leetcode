class Solution:
    def longestAwesome(self, s: str) -> int:
        first = {0: 0}  # parity pattern -> the earliest prefix length with it (0: the empty prefix)
        mask = best = 0
        for i, ch in enumerate(s, 1):
            mask ^= 1 << int(ch)  # flip this digit's parity
            if mask in first:
                best = max(best, i - first[mask])  # every digit even in between
            for d in range(10):  # or exactly one digit odd (it goes in the middle)
                other = mask ^ (1 << d)
                if other in first:
                    best = max(best, i - first[other])
            first.setdefault(mask, i)
        return best
