class Solution:
    def minDominoRotations(self, tops: List[int], bottoms: List[int]) -> int:
        def rotations(value: int) -> float:
            """Fewest rotations that make one whole row equal to `value` (inf if a domino lacks the value)."""
            for_top = for_bottom = 0
            for t, b in zip(tops, bottoms):
                if t != value and b != value:
                    return inf
                for_top += t != value  # rotations so that the top row shows `value` everywhere
                for_bottom += b != value
            return min(for_top, for_bottom)

        best = min(rotations(tops[0]), rotations(bottoms[0]))
        return -1 if best == inf else best
