class Solution:
    def closestTarget(self, words: List[str], target: str, startIndex: int) -> int:
        n = len(words)
        dists = [min(abs(i - startIndex), n - abs(i - startIndex))  # one way or the other round the circle
                 for i, w in enumerate(words) if w == target]
        return min(dists, default=-1)
