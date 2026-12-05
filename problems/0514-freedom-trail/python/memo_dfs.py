class Solution:
    def findRotateSteps(self, ring: str, key: str) -> int:
        n = len(ring)
        positions = defaultdict(list)
        for i, c in enumerate(ring):
            positions[c].append(i)

        @cache
        def best(k: int, pos: int) -> int:
            """Fewest rotation steps to spell key[k:] when ring position pos is at the top."""
            if k == len(key):
                return 0
            return min(
                min(abs(p - pos), n - abs(p - pos)) + best(k + 1, p)
                for p in positions[key[k]]
            )

        return best(0, 0) + len(key)
