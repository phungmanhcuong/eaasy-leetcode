class Solution:
    def constructArray(self, n: int, k: int) -> List[int]:
        res = []
        lo, hi = 1, k + 1
        while lo <= hi:  # the numbers 1 .. k + 1, alternately from the bottom and from the top
            res.append(lo)
            lo += 1
            if lo <= hi:
                res.append(hi)
                hi -= 1
        res.extend(range(k + 2, n + 1))  # the rest ascending: differences of 1 (and one already used)
        return res
