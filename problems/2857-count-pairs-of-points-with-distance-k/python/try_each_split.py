class Solution:
    def countPairs(self, coordinates: List[List[int]], k: int) -> int:
        seen = Counter()  # earlier points
        pairs = 0
        for x, y in coordinates:
            for a in range(k + 1):  # x part of the distance is a, y part is k - a
                pairs += seen[(x ^ a, y ^ (k - a))]
            seen[(x, y)] += 1
        return pairs
