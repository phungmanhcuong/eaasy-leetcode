class Solution:
    def dividePlayers(self, skill: List[int]) -> int:
        s = sorted(skill)
        target = s[0] + s[-1]  # the weakest must team with the strongest
        chemistry = 0
        for i in range(len(s) // 2):
            a, b = s[i], s[-1 - i]
            if a + b != target:
                return -1
            chemistry += a * b
        return chemistry
