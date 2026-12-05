class Solution:
    def partitionLabels(self, s: str) -> List[int]:
        last = {c: i for i, c in enumerate(s)}
        res = []
        start = end = 0  # the current part must reach at least index `end`
        for i, c in enumerate(s):
            end = max(end, last[c])
            if i == end:  # every letter seen so far ends here: cut
                res.append(end - start + 1)
                start = i + 1
        return res
