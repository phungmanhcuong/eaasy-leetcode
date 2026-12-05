class Solution:
    def maxDepthAfterSplit(self, seq: str) -> List[int]:
        res = []
        depth = 0
        for c in seq:
            if c == "(":
                depth += 1
                res.append(depth % 2)  # the depth of this pair decides its group
            else:
                res.append(depth % 2)  # the same value as its opening partner
                depth -= 1
        return res
