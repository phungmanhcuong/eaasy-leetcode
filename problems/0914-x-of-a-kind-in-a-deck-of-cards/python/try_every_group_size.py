class Solution:
    def hasGroupsSizeX(self, deck: List[int]) -> bool:
        counts = Counter(deck).values()
        return any(all(c % x == 0 for c in counts) for x in range(2, min(counts) + 1))
