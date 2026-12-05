class Solution:
    def minSteps(self, s: str, t: str) -> int:
        a, b = Counter(s), Counter(t)
        return sum(abs(a[c] - b[c]) for c in set(s) | set(t))  # each missing copy is added where it lacks
