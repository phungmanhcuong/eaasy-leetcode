class Solution:
    def mostPoints(self, questions: List[List[int]]) -> int:
        n = len(questions)
        best = [0] * (n + 1)  # best[i]: most points from question i onwards
        for i in range(n - 1, -1, -1):
            points, skip = questions[i]
            nxt = min(n, i + skip + 1)  # the first question you may answer after solving i
            best[i] = max(best[i + 1], points + best[nxt])
        return best[0]
