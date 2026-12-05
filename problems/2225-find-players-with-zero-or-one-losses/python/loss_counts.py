class Solution:
    def findWinners(self, matches: List[List[int]]) -> List[List[int]]:
        losses = Counter()
        for winner, loser in matches:
            losses[winner] += 0  # a winner has played, even with no losses
            losses[loser] += 1
        return [sorted(p for p, c in losses.items() if c == 0), sorted(p for p, c in losses.items() if c == 1)]
