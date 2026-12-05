class Solution:
    def numRabbits(self, answers: List[int]) -> int:
        free = defaultdict(int)  # answer -> places still free in its open group
        total = 0
        for a in answers:
            if free[a] == 0:
                total += a + 1  # open a new group of a + 1 rabbits
                free[a] = a  # this rabbit takes one place
            else:
                free[a] -= 1
        return total
