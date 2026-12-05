class Solution:
    def longestSubstring(self, s: str, k: int) -> int:
        if len(s) < k:
            return 0
        count = Counter(s)
        for c, n in count.items():
            if n < k:
                # c cannot be part of any valid substring: the answer lies inside one of the pieces between its copies
                return max(self.longestSubstring(piece, k) for piece in s.split(c))
        return len(s)  # every letter present occurs at least k times
