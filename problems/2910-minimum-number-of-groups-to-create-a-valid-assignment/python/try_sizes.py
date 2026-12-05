class Solution:
    def minGroupsForValidAssignment(self, balls: List[int]) -> int:
        counts = list(Counter(balls).values())
        for k in range(min(counts), 0, -1):  # boxes hold k or k + 1 balls; bigger k = fewer boxes
            boxes = 0
            for c in counts:
                g = (c + k) // (k + 1)  # as few boxes as possible: fill them with k + 1
                if g * k > c:
                    break  # too few balls to put at least k in each box
                boxes += g
            else:
                return boxes
        return len(balls)  # never reached: k = 1 always works
