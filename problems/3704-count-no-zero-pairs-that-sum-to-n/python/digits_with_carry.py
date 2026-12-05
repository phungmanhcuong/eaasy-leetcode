class Solution:
    def countNoZeroPairs(self, n: int) -> int:
        digits = [int(c) for c in str(n)][::-1]  # lowest place first
        ways = {(0, 1, 1): 1}  # (carry, a still has digits, b still has digits) -> count
        for pos, target in enumerate(digits):
            nxt = defaultdict(int)
            for (c, aa, ba), cur in ways.items():
                for na in range(aa + 1):  # a may end here (only after its first digit)
                    if pos == 0 and na == 0:
                        continue
                    for nb in range(ba + 1):
                        if pos == 0 and nb == 0:
                            continue
                        for da in (range(1, 10) if na else (0,)):
                            for db in (range(1, 10) if nb else (0,)):
                                total = da + db + c
                                if total % 10 == target:
                                    nxt[(total // 10, na, nb)] += cur
            ways = nxt
        return sum(v for (c, _, _), v in ways.items() if c == 0)  # no carry left over
