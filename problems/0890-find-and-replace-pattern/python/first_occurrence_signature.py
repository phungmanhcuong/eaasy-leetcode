class Solution:
    def findAndReplacePattern(self, words: List[str], pattern: str) -> List[str]:
        def signature(s: str) -> List[int]:
            """Each letter replaced by the index of its first occurrence: "abb" -> [0, 1, 1]."""
            return [s.index(c) for c in s]

        target = signature(pattern)
        return [w for w in words if signature(w) == target]
