class Solution:
    def shortestSequence(self, rolls: List[int], k: int) -> int:
        seen, rounds = set(), 0
        for r in rolls:
            seen.add(r)
            if len(seen) == k:  # every value showed up: one more round is complete
                rounds += 1
                seen.clear()
        return rounds + 1  # every sequence of length `rounds` exists; some of length rounds + 1 does not
