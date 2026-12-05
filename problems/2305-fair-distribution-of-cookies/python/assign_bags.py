class Solution:
    def distributeCookies(self, cookies: List[int], k: int) -> int:
        total = [0] * k
        best = inf

        def give(i: int) -> None:
            nonlocal best
            if i == len(cookies):
                best = min(best, max(total))
                return
            tried = set()
            for c in range(k):
                if total[c] in tried or total[c] + cookies[i] >= best:
                    continue  # a child with the same total gives the same result; or this branch cannot win
                tried.add(total[c])
                total[c] += cookies[i]
                give(i + 1)
                total[c] -= cookies[i]

        give(0)
        return best
