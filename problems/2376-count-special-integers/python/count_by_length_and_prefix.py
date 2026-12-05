class Solution:
    def countSpecialNumbers(self, n: int) -> int:
        def arrange(free: int, slots: int) -> int:
            """Ways to fill `slots` places with different digits chosen from `free` digits."""
            ways = 1
            for i in range(slots):
                ways *= free - i
            return ways

        s = str(n)
        d = len(s)
        total = sum(9 * arrange(9, length - 1) for length in range(1, d))  # all numbers with fewer digits
        used = set()
        for i, ch in enumerate(s):
            digit = int(ch)
            for x in range(1 if i == 0 else 0, digit):
                if x not in used:
                    total += arrange(9 - i, d - 1 - i)  # x here, any unused digits after it
            if digit in used:
                return total  # n's own prefix repeats a digit: nothing more fits
            used.add(digit)
        return total + 1  # n itself has distinct digits
