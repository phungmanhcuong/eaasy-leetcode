class Solution:
    def partitionString(self, s: str) -> List[str]:
        seen, res, cur = set(), [], ""
        for c in s:
            cur += c
            if cur not in seen:  # a new piece: keep it and start again
                seen.add(cur)
                res.append(cur)
                cur = ""
        return res  # a leftover piece that was seen before is dropped
