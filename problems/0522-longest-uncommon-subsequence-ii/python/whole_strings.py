class Solution:
    def findLUSlength(self, strs: List[str]) -> int:
        def is_subsequence(a: str, b: str) -> bool:
            """Is a a subsequence of b? (problem 392)"""
            it = iter(b)
            return all(c in it for c in a)  # each `in` consumes the iterator up to the match

        best = -1
        for i, s in enumerate(strs):
            # s also occurring inside another string (equal strings included) rules it out
            if all(i == j or not is_subsequence(s, t) for j, t in enumerate(strs)):
                best = max(best, len(s))
        return best
