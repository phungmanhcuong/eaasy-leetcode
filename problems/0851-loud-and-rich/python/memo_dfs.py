class Solution:
    def loudAndRich(self, richer: List[List[int]], quiet: List[int]) -> List[int]:
        n = len(quiet)
        richer_than = [[] for _ in range(n)]  # richer_than[x]: people directly richer than x
        for a, b in richer:
            richer_than[b].append(a)

        @cache
        def solve(x: int) -> int:
            """The quietest person among x and everyone richer than x."""
            best = x
            for y in richer_than[x]:
                candidate = solve(y)  # covers everyone richer than y as well
                if quiet[candidate] < quiet[best]:
                    best = candidate
            return best

        return [solve(x) for x in range(n)]
