class Solution:
    def minStickers(self, stickers: List[str], target: str) -> int:
        counts = [Counter(s) for s in stickers]

        @cache
        def solve(remaining: str) -> float:
            """Fewest stickers for these remaining letters (a sorted string)."""
            if not remaining:
                return 0
            best = inf
            for count in counts:
                if remaining[0] not in count:
                    continue  # some sticker must supply the first letter: try only those
                have = dict(count)
                rest = []
                for c in remaining:
                    if have.get(c, 0) > 0:
                        have[c] -= 1
                    else:
                        rest.append(c)
                best = min(best, 1 + solve("".join(rest)))
            return best

        # the order of the letters is irrelevant: a canonical (sorted) form improves the memo
        res = solve("".join(sorted(target)))
        return -1 if res == inf else res
