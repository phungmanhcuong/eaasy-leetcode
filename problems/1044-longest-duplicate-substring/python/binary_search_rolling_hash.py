class Solution:
    def longestDupSubstring(self, s: str) -> str:
        n = len(s)
        codes = [ord(c) for c in s]
        mod = (1 << 61) - 1
        base = 131

        def duplicate_of_length(length: int) -> int:
            """Start of some substring of the given length that occurs twice, or -1."""
            h = 0
            for c in codes[:length]:
                h = (h * base + c) % mod
            top = pow(base, length - 1, mod)  # the weight of the character that leaves the window
            seen = {h: 0}  # hash -> a start with that hash
            for start in range(1, n - length + 1):
                h = ((h - codes[start - 1] * top) * base + codes[start + length - 1]) % mod
                earlier = seen.get(h)
                if earlier is not None and s[earlier : earlier + length] == s[start : start + length]:
                    return start  # equal hashes confirmed by a direct comparison
                seen.setdefault(h, start)
            return -1

        lo, hi = 0, n - 1  # a duplicate of length lo exists (the empty string)
        best_start = 0
        while lo < hi:
            mid = (lo + hi + 1) // 2
            start = duplicate_of_length(mid)
            if start >= 0:
                lo, best_start = mid, start  # if a length works, every shorter length works too
            else:
                hi = mid - 1
        return s[best_start : best_start + lo]
