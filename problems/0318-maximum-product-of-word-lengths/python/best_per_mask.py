class Solution:
    def maxProduct(self, words: List[str]) -> int:
        longest = {}  # letter set (as a mask) -> length of the longest word with that set
        for w in words:
            m = 0
            for c in set(w):
                m |= 1 << (ord(c) - 97)
            if len(w) > longest.get(m, 0):
                longest[m] = len(w)
        items = list(longest.items())
        best = 0
        for i, (m1, len1) in enumerate(items):
            for m2, len2 in items[i + 1:]:
                if m1 & m2 == 0 and len1 * len2 > best:
                    best = len1 * len2
        return best
