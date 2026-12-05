class Solution:
    def findReplaceString(self, s: str, indices: List[int], sources: List[str], targets: List[str]) -> str:
        op_at = {}  # index -> (source, target) of the operation that matches there
        for i, source, target in zip(indices, sources, targets):
            if s.startswith(source, i):  # checked against the ORIGINAL string
                op_at[i] = (source, target)
        res = []
        i = 0
        while i < len(s):
            if i in op_at:
                source, target = op_at[i]
                res.append(target)
                i += len(source)  # skip the replaced part
            else:
                res.append(s[i])
                i += 1
        return "".join(res)
