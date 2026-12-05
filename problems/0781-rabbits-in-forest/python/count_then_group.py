class Solution:
    def numRabbits(self, answers: List[int]) -> int:
        total = 0
        for answer, c in Counter(answers).items():
            size = answer + 1  # a rabbit answering x belongs to a group of x + 1
            total += -(-c // size) * size  # ceiling division: the groups needed, all counted in full
        return total
