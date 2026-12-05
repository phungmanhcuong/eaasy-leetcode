class Solution:
    def beautifulIndices(self, s: str, a: str, b: str, k: int) -> List[int]:
        def starts(p: str) -> List[int]:
            return [i for i in range(len(s) - len(p) + 1) if s.startswith(p, i)]

        pa, pb = starts(a), starts(b)
        res, j = [], 0
        for i in pa:
            while j < len(pb) and pb[j] < i - k:
                j += 1  # too far to the left for this i (and every later i)
            if j < len(pb) and pb[j] <= i + k:
                res.append(i)
        return res
