class Solution:
    def tallestBillboard(self, rods: List[int]) -> int:
        # best[d]: largest height of the SHORTER support over all ways to reach a height difference of d
        best = {0: 0}
        for r in rods:
            nxt = dict(best)  # the rod is left out
            for d, shorter in best.items():
                nxt[d + r] = max(nxt.get(d + r, 0), shorter)  # welded onto the taller support
                nd = abs(d - r)
                nxt[nd] = max(nxt.get(nd, 0), shorter + min(d, r))  # welded onto the shorter support
            best = nxt
        return best[0]
