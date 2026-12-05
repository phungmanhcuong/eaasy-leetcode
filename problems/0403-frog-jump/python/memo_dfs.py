class Solution:
    def canCross(self, stones: List[int]) -> bool:
        positions = set(stones)
        last = stones[-1]

        @cache
        def reach(pos: int, k: int) -> bool:
            """Can the last stone be reached from the stone at pos, having arrived there with a jump of k?"""
            if pos == last:
                return True
            return any(
                nxt > 0 and pos + nxt in positions and reach(pos + nxt, nxt)
                for nxt in (k - 1, k, k + 1)
            )

        return reach(0, 0)
