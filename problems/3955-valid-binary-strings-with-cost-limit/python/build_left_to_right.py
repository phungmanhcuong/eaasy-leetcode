class Solution:
    def generateValidStrings(self, n: int, k: int) -> List[str]:
        res = []

        def build(cur: List[str], cost: int) -> None:
            pos = len(cur)
            if pos == n:
                res.append("".join(cur))
                return
            build(cur + ["0"], cost)
            if (pos == 0 or cur[-1] == "0") and cost + pos <= k:  # no two 1s together, cost within k
                build(cur + ["1"], cost + pos)

        build([], 0)
        return res
