class Solution:
    def maxNumOfSubstrings(self, s: str) -> List[str]:
        first, last = {}, {}
        for i, ch in enumerate(s):
            first.setdefault(ch, i)
            last[ch] = i
        pieces = []  # (start, end) of each valid piece
        for ch in first:
            start, end = first[ch], last[ch]
            i, valid = start, True
            while i <= end:  # grow until every letter inside is complete
                d = s[i]
                if first[d] < start:
                    valid = False  # it would have to reach further left: a piece starting at another letter covers it
                    break
                end = max(end, last[d])
                i += 1
            if valid:
                pieces.append((start, end))
        res, last_end = [], -1
        for start, end in sorted(pieces, key=lambda p: p[1]):  # earliest end first
            if start > last_end:  # does not overlap the pieces already taken
                res.append(s[start : end + 1])
                last_end = end
        return res
