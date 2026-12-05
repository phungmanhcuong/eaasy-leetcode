class Solution:
    def rankTeams(self, votes: List[str]) -> str:
        positions = len(votes[0])
        count = {team: [0] * positions for team in votes[0]}  # count[team][p]: votes at position p
        for v in votes:
            for p, team in enumerate(v):
                count[team][p] += 1
        # more votes at an earlier position wins; negate for an ascending sort; alphabetical last
        return "".join(sorted(votes[0], key=lambda t: ([-c for c in count[t]], t)))
