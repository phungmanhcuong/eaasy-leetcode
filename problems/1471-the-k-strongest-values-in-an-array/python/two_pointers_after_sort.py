class Solution:
    def getStrongest(self, arr: List[int], k: int) -> List[int]:
        a = sorted(arr)
        median = a[(len(a) - 1) // 2]
        lo, hi = 0, len(a) - 1
        res = []
        for _ in range(k):
            # the strongest value left is at one of the two ends; on a tie the larger value wins
            if median - a[lo] > a[hi] - median:
                res.append(a[lo])
                lo += 1
            else:
                res.append(a[hi])
                hi -= 1
        return res
