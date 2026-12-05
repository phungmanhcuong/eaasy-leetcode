class Solution:
    def makesquare(self, matchsticks: List[int]) -> bool:
        total = sum(matchsticks)
        if len(matchsticks) < 4 or total % 4:
            return False
        side = total // 4
        sticks = sorted(matchsticks, reverse=True)  # longest first: wrong branches die early
        if sticks[0] > side:
            return False
        sides = [0, 0, 0, 0]

        def place(index: int) -> bool:
            if index == len(sticks):
                return True  # all sticks placed and no side overfull: every side is exactly full
            tried = set()
            for s in range(4):
                # sides with equal length are interchangeable: try only one of them
                if sides[s] + sticks[index] > side or sides[s] in tried:
                    continue
                tried.add(sides[s])
                sides[s] += sticks[index]
                if place(index + 1):
                    return True
                sides[s] -= sticks[index]
            return False

        return place(0)
