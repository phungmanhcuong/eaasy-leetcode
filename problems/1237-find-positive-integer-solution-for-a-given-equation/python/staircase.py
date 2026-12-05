class Solution:
    def findSolution(self, customfunction: "CustomFunction", z: int) -> List[List[int]]:
        res = []
        x, y = 1, 1000
        while x <= 1000 and y >= 1:
            value = customfunction.f(x, y)
            if value < z:
                x += 1  # every smaller y is even smaller: this x is done
            elif value > z:
                y -= 1  # every larger x is even larger: this y is done
            else:
                res.append([x, y])
                x += 1
                y -= 1
        return res
