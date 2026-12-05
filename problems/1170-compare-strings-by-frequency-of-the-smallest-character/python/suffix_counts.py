class Solution:
    def numSmallerByFrequency(self, queries: List[str], words: List[str]) -> List[int]:
        def f(s: str) -> int:
            """Frequency of the smallest letter of s."""
            return s.count(min(s))

        exact = [0] * 12  # exact[v]: words with f == v (words have at most 10 letters)
        for w in words:
            exact[f(w)] += 1
        greater = [0] * 12  # greater[v]: words with f > v
        for v in range(10, -1, -1):
            greater[v] = greater[v + 1] + exact[v + 1]
        return [greater[f(q)] for q in queries]
