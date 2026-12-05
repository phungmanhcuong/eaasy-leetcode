class Solution:
    def residuePrefixes(self, s: str) -> int:
        seen, count = set(), 0
        for i, c in enumerate(s):
            seen.add(c)
            if len(seen) == (i + 1) % 3:  # prefix length i + 1
                count += 1
        return count
