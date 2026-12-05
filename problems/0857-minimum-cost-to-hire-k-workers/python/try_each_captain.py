class Solution:
    def mincostToHireWorkers(self, quality: List[int], wage: List[int], k: int) -> float:
        best = inf
        for cq, cw in zip(quality, wage):  # this worker sets the pay rate cw / cq
            # workers whose own ratio is not higher are satisfied by that rate
            eligible = sorted(q for q, w in zip(quality, wage) if w * cq <= cw * q)
            if len(eligible) >= k:
                # the k cheapest at this rate; if the captain is not among them, the same group is found
                # with a lower rate under another captain
                best = min(best, sum(eligible[:k]) * cw / cq)
        return best
