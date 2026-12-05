class Solution:
    def maxEnvelopes(self, envelopes: List[List[int]]) -> int:
        # width ascending; for equal widths height DESCENDING, so that two of them can never both be picked
        env = sorted(envelopes, key=lambda e: (e[0], -e[1]))
        tails = []  # problem 300: smallest last height of a chain of each length
        for _, h in env:
            pos = bisect_left(tails, h)
            if pos == len(tails):
                tails.append(h)
            else:
                tails[pos] = h
        return len(tails)
