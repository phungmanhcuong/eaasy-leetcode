class Solution:
    def splitWordsBySeparator(self, words: List[str], separator: str) -> List[str]:
        return [piece for w in words for piece in w.split(separator) if piece]  # keep non-empty pieces
