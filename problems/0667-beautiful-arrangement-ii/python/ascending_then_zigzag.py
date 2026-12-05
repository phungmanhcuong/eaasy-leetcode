class Solution:
    def constructArray(self, n: int, k: int) -> List[int]:
        res = list(range(1, n - k))  # 1 .. n - k - 1: differences of 1
        lo, hi = n - k, n
        while lo <= hi:  # the last k + 1 numbers in zigzag: differences k, k - 1, ..., 1
            res.append(lo)
            lo += 1
            if lo <= hi:
                res.append(hi)
                hi -= 1
        return res
