class TopVotedCandidate:
    def __init__(self, persons: List[int], times: List[int]):
        self.times = times
        self.leaders = []  # leaders[i]: who leads right after vote i
        votes = defaultdict(int)
        leader, most = -1, 0
        for p in persons:
            votes[p] += 1
            if votes[p] >= most:  # >= : on a tie the candidate who was voted for most recently leads
                most, leader = votes[p], p
            self.leaders.append(leader)

    def q(self, t: int) -> int:
        return self.leaders[bisect_right(self.times, t) - 1]  # the last vote cast at or before t
