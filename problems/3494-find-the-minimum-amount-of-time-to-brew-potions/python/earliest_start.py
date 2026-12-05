class Solution:
    def minTime(self, skill: List[int], mana: List[int]) -> int:
        n = len(skill)
        before = [0, *accumulate(skill)]  # before[i]: total skill of wizards 0 .. i-1
        done = [0] * n  # when each wizard finishes the previous potion
        for m in mana:
            start = max(done[i] - m * before[i] for i in range(n))  # wizard i must be free on arrival
            done = [start + m * before[i + 1] for i in range(n)]  # no waiting between wizards
        return done[-1]
