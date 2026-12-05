class Solution:
    def countGoodIntegersOnPath(self, l: int, r: int, directions: str) -> int:
        on_path = [False] * 16
        row = col = 0
        on_path[0] = True
        for c in directions:
            if c == "D":
                row += 1
            else:
                col += 1
            on_path[row * 4 + col] = True  # row-major position of the cell

        def up_to(x: int) -> int:
            """Good numbers from 0 to x (as 16-digit strings with leading zeros)."""
            if x < 0:
                return 0
            digits = list(map(int, f"{x:016d}"))

            @lru_cache(None)
            def go(pos: int, last: int, tight: bool) -> int:
                if pos == 16:
                    return 1
                total = 0
                for d in range(digits[pos] + 1 if tight else 10):
                    if on_path[pos] and d < last:
                        continue  # the path digits must not go down
                    total += go(pos + 1, d if on_path[pos] else last, tight and d == digits[pos])
                return total

            return go(0, 0, True)

        return up_to(r) - up_to(l - 1)
