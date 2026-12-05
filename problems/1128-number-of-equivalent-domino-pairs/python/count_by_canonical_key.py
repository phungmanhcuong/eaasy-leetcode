class Solution:
    def numEquivDominoPairs(self, dominoes: List[List[int]]) -> int:
        seen = Counter()
        pairs = 0
        for a, b in dominoes:
            key = (a, b) if a <= b else (b, a)  # a domino may be rotated: order does not matter
            pairs += seen[key]  # one pair with each equivalent domino seen before
            seen[key] += 1
        return pairs
