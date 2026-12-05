class Solution:
    def concatHex36(self, n: int) -> str:
        def in_base(x: int, base: int) -> str:
            digits = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ"
            out = ""
            while x:
                x, r = divmod(x, base)
                out = digits[r] + out  # lowest digit first, so add in front
            return out

        return in_base(n * n, 16) + in_base(n ** 3, 36)
