class Solution:
    def isAlienSorted(self, words: List[str], order: str) -> bool:
        rank = {c: i for i, c in enumerate(order)}
        translated = [[rank[c] for c in word] for word in words]  # lists compare lexicographically
        return all(a <= b for a, b in zip(translated, translated[1:]))
