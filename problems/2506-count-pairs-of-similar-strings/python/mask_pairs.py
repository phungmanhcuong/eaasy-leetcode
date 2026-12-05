class Solution:
    def similarPairs(self, words: List[str]) -> int:
        seen = Counter()  # letter set -> words so far with it
        pairs = 0
        for w in words:
            key = frozenset(w)
            pairs += seen[key]  # pairs with every earlier word using the same letters
            seen[key] += 1
        return pairs
