class Solution:
    def maximumNumberOfStringPairs(self, words: List[str]) -> int:
        seen = set()
        pairs = 0
        for w in words:
            if w[::-1] in seen:
                pairs += 1  # its partner came earlier
            seen.add(w)
        return pairs
