class Solution:
    def maximumCoins(self, coins: List[List[int]], k: int) -> int:
        def best_from_starts(segs) -> int:
            """Best window of k bags that starts at some segment's left end."""
            segs.sort()
            n = len(segs)
            best = full = j = 0  # full: coins of segments fully inside; j: first segment not fully inside
            for i in range(n):
                end = segs[i][0] + k - 1
                while j < n and segs[j][1] <= end:
                    full += (segs[j][1] - segs[j][0] + 1) * segs[j][2]
                    j += 1
                part = (end - segs[j][0] + 1) * segs[j][2] if j < n and segs[j][0] <= end else 0
                best = max(best, full + part)
                if j > i:
                    full -= (segs[i][1] - segs[i][0] + 1) * segs[i][2]  # segment i leaves the window
                else:
                    j = i + 1  # segment i was only partly inside; nothing is counted in full
            return best

        mirrored = [[-r, -l, c] for l, r, c in coins]  # flip the line
        return max(best_from_starts([list(x) for x in coins]), best_from_starts(mirrored))
