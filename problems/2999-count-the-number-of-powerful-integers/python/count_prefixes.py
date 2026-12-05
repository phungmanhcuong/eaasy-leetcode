class Solution:
    def numberOfPowerfulInt(self, start: int, finish: int, limit: int, s: str) -> int:
        def up_to(x: int) -> int:
            """Powerful numbers from 1 to x."""
            t = str(x)
            if len(t) < len(s):
                return 0
            p = len(t) - len(s)  # how many digits come before s
            count = 0
            for i in range(p):
                d = int(t[i])
                # put a smaller digit here (at most limit); the remaining prefix digits are free
                count += min(d, limit + 1) * (limit + 1) ** (p - i - 1)
                if d > limit:
                    return count  # we cannot copy x's digit here, so nothing more fits
            if t[p:] >= s:
                count += 1  # the prefix equals x's prefix, and s still fits under x's end
            return count

        return up_to(finish) - up_to(start - 1)
