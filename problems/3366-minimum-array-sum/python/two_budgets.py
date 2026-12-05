class Solution:
    def minArraySum(self, nums: List[int], k: int, op1: int, op2: int) -> int:
        best = [[inf] * (op2 + 1) for _ in range(op1 + 1)]  # smallest sum using a halvings, b subtractions
        best[0][0] = 0
        for x in nums:
            half = (x + 1) // 2
            sub = x - k if x >= k else None
            both = min([v for v in ((half - k) if half >= k else None, (x - k + 1) // 2 if x >= k else None)
                        if v is not None], default=None)  # halve then subtract, or subtract then halve
            nxt = [[inf] * (op2 + 1) for _ in range(op1 + 1)]
            for a in range(op1 + 1):
                for b in range(op2 + 1):
                    cur = best[a][b]
                    if cur == inf:
                        continue
                    nxt[a][b] = min(nxt[a][b], cur + x)  # leave it
                    if a < op1:
                        nxt[a + 1][b] = min(nxt[a + 1][b], cur + half)
                    if b < op2 and sub is not None:
                        nxt[a][b + 1] = min(nxt[a][b + 1], cur + sub)
                    if a < op1 and b < op2 and both is not None:
                        nxt[a + 1][b + 1] = min(nxt[a + 1][b + 1], cur + both)
            best = nxt
        return min(min(row) for row in best)
