class Solution:
    def findThePrefixCommonArray(self, A: List[int], B: List[int]) -> List[int]:
        seen = [0] * (len(A) + 1)
        res, common = [], 0
        for a, b in zip(A, B):
            for v in (a, b):
                seen[v] += 1
                if seen[v] == 2:
                    common += 1  # now in both prefixes
            res.append(common)
        return res
