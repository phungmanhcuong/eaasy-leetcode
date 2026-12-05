class Solution:
    def largestNumber(self, cost: List[int], target: int) -> str:
        most = [0] + [-1] * target  # most[t]: most digits with total cost exactly t (-1: impossible)
        for t in range(1, target + 1):
            for c in cost:
                if c <= t and most[t - c] >= 0:
                    most[t] = max(most[t], most[t - c] + 1)
        if most[target] < 0:
            return "0"
        out, t = [], target
        while t:
            for d in range(9, 0, -1):  # the largest digit that still allows the most digits
                c = cost[d - 1]
                if c <= t and most[t - c] == most[t] - 1:
                    out.append(str(d))
                    t -= c
                    break
        return "".join(out)
