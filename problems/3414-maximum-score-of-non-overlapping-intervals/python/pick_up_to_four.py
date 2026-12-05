class Solution:
    def maximumWeight(self, intervals: List[List[int]]) -> List[int]:
        n = len(intervals)
        order = sorted(range(n), key=lambda i: intervals[i][0])
        starts = [intervals[i][0] for i in order]
        # best[i][t] = (-weight, sorted indexes): smaller is better, so min() picks the winner
        best = [[(0, ())] * 5 for _ in range(n + 1)]
        for i in range(n - 1, -1, -1):
            l, r, w = intervals[order[i]]
            nxt = bisect_right(starts, r)  # touching ends count as overlapping
            row = [(0, ())]
            for t in range(1, 5):
                neg, picks = best[nxt][t - 1]
                take = (neg - w, tuple(sorted(picks + (order[i],))))
                row.append(min(best[i + 1][t], take))  # skip or take interval i
            best[i] = row
        return list(best[0][4][1])
