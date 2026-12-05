class Solution:
    def longestWPI(self, hours: List[int]) -> int:
        first = {}  # prefix score -> first day index where it occurs
        score = best = 0  # score: tiring days minus non-tiring days so far
        for i, h in enumerate(hours):
            score += 1 if h > 8 else -1
            if score > 0:
                best = i + 1  # the whole prefix is well-performing
            elif score - 1 in first:
                best = max(best, i - first[score - 1])  # the earliest prefix that is lower by one
            first.setdefault(score, i)
        return best
