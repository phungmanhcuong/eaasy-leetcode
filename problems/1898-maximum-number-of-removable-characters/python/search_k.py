class Solution:
    def maximumRemovals(self, s: str, p: str, removable: List[int]) -> int:
        def still_subsequence(k: int) -> bool:
            gone = set(removable[:k])
            j = 0
            for i, ch in enumerate(s):
                if j < len(p) and i not in gone and ch == p[j]:
                    j += 1  # matched the next letter of p
            return j == len(p)

        lo, hi = 0, len(removable)  # the largest k that keeps p a subsequence
        while lo < hi:
            mid = (lo + hi + 1) // 2
            if still_subsequence(mid):
                lo = mid
            else:
                hi = mid - 1
        return lo
