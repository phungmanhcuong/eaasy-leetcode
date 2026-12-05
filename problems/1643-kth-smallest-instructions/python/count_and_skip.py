class Solution:
    def kthSmallestPath(self, destination: List[int], k: int) -> str:
        v, h = destination  # moves down, moves right
        out = []
        while h or v:
            start_with_h = comb(h - 1 + v, v) if h else 0  # strings beginning with H ("H" < "V")
            if k <= start_with_h:
                out.append("H")
                h -= 1
            else:
                out.append("V")  # skip the whole H block
                k -= start_with_h
                v -= 1
        return "".join(out)
