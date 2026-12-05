class Solution:
    def bestTeamScore(self, scores: List[int], ages: List[int]) -> int:
        # younger first; same age: lower score first (players of the same age never conflict)
        players = sorted(zip(ages, scores))
        best = []  # best[i]: highest team score whose last player (in this order) is players[i]
        for i, (_, s) in enumerate(players):
            best.append(s + max((best[j] for j in range(i) if players[j][1] <= s), default=0))
        return max(best)
