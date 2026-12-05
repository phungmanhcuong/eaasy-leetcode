class Solution:
    def kSimilarity(self, s1: str, s2: str) -> int:
        cur = list(s1)
        n = len(cur)
        best = n  # n - 1 swaps always suffice

        def search(i: int, swaps: int) -> None:
            nonlocal best
            while i < n and cur[i] == s2[i]:
                i += 1
            if i == n:
                best = min(best, swaps)
                return
            if swaps + 1 >= best:
                return  # at least one more swap is needed: no improvement possible
            for j in range(i + 1, n):
                if cur[j] == s2[i] and cur[j] != s2[j]:
                    perfect = cur[i] == s2[j]  # this swap fixes both positions
                    cur[i], cur[j] = cur[j], cur[i]
                    search(i + 1, swaps + 1)
                    cur[i], cur[j] = cur[j], cur[i]
                    if perfect:
                        break  # a swap that fixes two positions is never worse than any other choice

        search(0, 0)
        return best
