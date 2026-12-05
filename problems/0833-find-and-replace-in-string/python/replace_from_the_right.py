class Solution:
    def findReplaceString(self, s: str, indices: List[int], sources: List[str], targets: List[str]) -> str:
        res = s
        # rightmost operation first: a replacement never shifts the positions to its left
        for i, source, target in sorted(zip(indices, sources, targets), reverse=True):
            if s.startswith(source, i):  # compare with the original text
                res = res[:i] + target + res[i + len(source):]
        return res
