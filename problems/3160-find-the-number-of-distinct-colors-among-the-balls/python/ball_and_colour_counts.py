class Solution:
    def queryResults(self, limit: int, queries: List[List[int]]) -> List[int]:
        colour_of = {}  # ball -> colour
        balls = Counter()  # colour -> how many balls have it
        res = []
        for ball, colour in queries:
            if ball in colour_of:
                old = colour_of[ball]
                balls[old] -= 1
                if balls[old] == 0:
                    del balls[old]  # nobody has the old colour any more
            colour_of[ball] = colour
            balls[colour] += 1
            res.append(len(balls))
        return res
