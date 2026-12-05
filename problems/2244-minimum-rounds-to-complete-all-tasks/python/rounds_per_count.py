class Solution:
    def minimumRounds(self, tasks: List[int]) -> int:
        rounds = 0
        for c in Counter(tasks).values():
            if c == 1:
                return -1  # a single task cannot be done in a round of 2 or 3
            rounds += (c + 2) // 3  # as many 3s as possible; a leftover of 1 or 2 costs one more round
        return rounds
