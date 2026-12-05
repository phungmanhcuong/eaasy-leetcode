class Solution:
    def getProbability(self, balls: List[int]) -> float:
        half = sum(balls) // 2
        good = total = 0

        def split(i: int, taken: int, colours1: int, colours2: int, ways: int) -> None:
            """Colour i next; box 1 has `taken` balls; colours1/2: different colours in each box so far."""
            nonlocal good, total
            if taken > half:
                return
            if i == len(balls):
                if taken == half:
                    total += ways
                    if colours1 == colours2:
                        good += ways
                return
            for put in range(balls[i] + 1):  # balls of colour i that go to box 1
                split(i + 1, taken + put, colours1 + (put > 0), colours2 + (put < balls[i]),
                      ways * comb(balls[i], put))  # which of the same-coloured balls go to box 1

        split(0, 0, 0, 0, 1)
        return good / total
