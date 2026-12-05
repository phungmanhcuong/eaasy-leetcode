class Solution:
    def getMaxGridHappiness(self, m: int, n: int, introvertsCount: int, extrovertsCount: int) -> int:
        top = 3 ** (n - 1)  # the weight of the oldest cell in the window

        def effect(me: int, other: int) -> int:
            """Score change when a person of type `me` gets neighbour `other` (both sides of the pair)."""
            if other == 0:
                return 0
            return (-30 if me == 1 else 20) + (-30 if other == 1 else 20)

        @cache
        def best(pos: int, intro: int, extro: int, window: int) -> int:
            """Best score for cells pos.. given the last n cells (0 empty, 1 introvert, 2 extrovert)."""
            if pos == m * n or (intro == 0 and extro == 0):
                return 0
            up = window // top  # the cell directly above (n cells back)
            left = window % 3 if pos % n else 0  # the cell to the left, if in the same row
            shifted = (window % top) * 3  # drop the oldest cell, make room for the new one
            result = best(pos + 1, intro, extro, shifted)  # leave this cell empty
            if intro:
                gain = 120 + effect(1, up) + effect(1, left)
                result = max(result, gain + best(pos + 1, intro - 1, extro, shifted + 1))
            if extro:
                gain = 40 + effect(2, up) + effect(2, left)
                result = max(result, gain + best(pos + 1, intro, extro - 1, shifted + 2))
            return result

        return best(0, introvertsCount, extrovertsCount, 0)
