class Solution:
    def crackSafe(self, n: int, k: int) -> str:
        res = "0" * n
        seen = {res}
        for _ in range(k ** n - 1):
            tail = res[len(res) - (n - 1):]  # the last n - 1 digits typed
            for d in range(k - 1, -1, -1):  # prefer the largest digit: 0 is kept for last
                if tail + str(d) not in seen:
                    seen.add(tail + str(d))
                    res += str(d)
                    break
        return res
