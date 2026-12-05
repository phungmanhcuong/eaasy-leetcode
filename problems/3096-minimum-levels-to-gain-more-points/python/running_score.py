class Solution:
    def minimumLevels(self, possible: List[int]) -> int:
        total = sum(1 if p else -1 for p in possible)  # a level gives +1 or -1
        alice = 0
        for i in range(len(possible) - 1):  # Bob must play at least one level
            alice += 1 if possible[i] else -1
            if alice > total - alice:
                return i + 1
        return -1
