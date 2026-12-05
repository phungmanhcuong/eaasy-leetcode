class Solution:
    def maxRemovals(self, source: str, pattern: str, targetIndices: List[int]) -> int:
        m = len(pattern)
        target = set(targetIndices)
        best = [0] + [-inf] * m  # best[j]: most removals while the first j pattern letters are matched
        for i, c in enumerate(source):
            gain = 1 if i in target else 0
            for j in range(m, -1, -1):  # high j first, so each letter is used once
                skip = best[j] + gain  # this letter is not part of the pattern: remove it if allowed
                use = best[j - 1] if j and c == pattern[j - 1] else -inf
                best[j] = max(skip, use)
        return best[m]
