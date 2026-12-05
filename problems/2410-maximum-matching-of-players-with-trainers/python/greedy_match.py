class Solution:
    def matchPlayersAndTrainers(self, players: List[int], trainers: List[int]) -> int:
        trainers = sorted(trainers)
        matched = j = 0
        for ability in sorted(players):  # weakest player first
            while j < len(trainers) and trainers[j] < ability:
                j += 1  # this trainer is too weak for everyone left
            if j == len(trainers):
                break
            matched += 1
            j += 1
        return matched
