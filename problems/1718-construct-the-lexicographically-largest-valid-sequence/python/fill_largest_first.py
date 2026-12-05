class Solution:
    def constructDistancedSequence(self, n: int) -> List[int]:
        res = [0] * (2 * n - 1)
        used = [False] * (n + 1)

        def fill(pos: int) -> bool:
            if pos == len(res):
                return True  # every place is filled
            if res[pos]:
                return fill(pos + 1)  # already taken by the second copy of a number
            for v in range(n, 0, -1):  # the largest number first gives the largest sequence
                other = pos if v == 1 else pos + v  # the two copies of v are exactly v apart
                if used[v] or other >= len(res) or res[other]:
                    continue
                res[pos] = res[other] = v
                used[v] = True
                if fill(pos + 1):
                    return True
                res[pos] = res[other] = 0  # undo and try a smaller number
                used[v] = False
            return False

        fill(0)
        return res
