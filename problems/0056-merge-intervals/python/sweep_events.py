class Solution:
    def merge(self, intervals: List[List[int]]) -> List[List[int]]:
        starts = sorted(iv[0] for iv in intervals)
        ends = sorted(iv[1] for iv in intervals)
        n = len(intervals)
        res = []
        block_start = 0  # index in `starts` where the current block begins
        for i in range(n):
            # the i-th end closes a block when the next start lies strictly behind it
            if i == n - 1 or starts[i + 1] > ends[i]:
                res.append([starts[block_start], ends[i]])
                block_start = i + 1
        return res
