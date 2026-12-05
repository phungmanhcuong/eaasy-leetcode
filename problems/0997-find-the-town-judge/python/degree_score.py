class Solution:
    def findJudge(self, n: int, trust: List[List[int]]) -> int:
        score = [0] * (n + 1)  # trusted by (+1 each) minus trusts (-1 each)
        for a, b in trust:
            score[a] -= 1
            score[b] += 1
        for person in range(1, n + 1):
            if score[person] == n - 1:  # trusted by all others and trusting nobody
                return person
        return -1
