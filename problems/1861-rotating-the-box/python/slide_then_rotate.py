class Solution:
    def rotateTheBox(self, box: List[List[str]]) -> List[List[str]]:
        m, n = len(box), len(box[0])
        for row in box:
            free = n - 1  # where the next stone lands, moving from the right
            for c in range(n - 1, -1, -1):
                if row[c] == "*":
                    free = c - 1  # an obstacle: stones to its left stop before it
                elif row[c] == "#":
                    row[c] = "."
                    row[free] = "#"
                    free -= 1
        return [[box[m - 1 - r][c] for r in range(m)] for c in range(n)]  # turn 90 degrees clockwise
