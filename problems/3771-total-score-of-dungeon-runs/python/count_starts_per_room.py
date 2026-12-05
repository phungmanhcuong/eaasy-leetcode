class Solution:
    def totalScore(self, hp: int, damage: List[int], requirement: List[int]) -> int:
        p = [0, *accumulate(damage)]  # p[i]: damage of the first i rooms
        total = 0
        for i, req in enumerate(requirement):  # room i scores for starts s <= i with p[s] >= need
            need = p[i + 1] + req - hp
            total += i + 1 - bisect_left(p, need, 0, i + 1)  # starts from the first such s up to i
        return total
