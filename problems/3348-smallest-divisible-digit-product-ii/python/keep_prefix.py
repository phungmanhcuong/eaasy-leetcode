class Solution:
    def smallestNumber(self, num: str, t: int) -> str:
        primes = (2, 3, 5, 7)
        need = [0] * 4  # exponents of 2, 3, 5, 7 in t
        for p, q in enumerate(primes):
            while t % q == 0:
                t //= q
                need[p] += 1
        if t != 1:
            return "-1"  # a digit product only has the primes 2, 3, 5, 7

        def take(miss, d):
            """What is still missing after using digit d."""
            r = miss[:]
            for p, q in enumerate(primes):
                while d % q == 0:
                    d //= q
                    r[p] = max(0, r[p] - 1)
            return r

        def fill(miss) -> str:
            """The fewest digits covering the missing primes, smallest arrangement first."""
            two, three = miss[0], miss[1]
            digits = [5] * miss[2] + [7] * miss[3] + [9] * (three // 2) + [8] * (two // 3)
            three, two = three % 2, two % 3
            if three and two:
                digits.append(6)  # a 6 covers a 3 and a 2
                three, two = 0, two - 1
            digits += [3] * three + ([4] if two == 2 else [2] if two == 1 else [])
            return "".join(map(str, sorted(digits)))

        n = len(num)
        limit = num.find("0") if "0" in num else n  # only the part before the first 0 can be kept
        left = [need]
        for i in range(limit):
            left.append(take(left[-1], int(num[i])))
        if limit == n and not any(left[n]):
            return num  # num itself already works
        for i in range(min(limit, n - 1), -1, -1):  # the first digit we raise (longest prefix first)
            for d in range(int(num[i]) + 1, 10):
                tail = fill(take(left[i], d))
                room = n - i - 1
                if len(tail) <= room:
                    return num[:i] + str(d) + "1" * (room - len(tail)) + tail
        tail = fill(need)  # a longer number: 1s and then the needed digits
        return "1" * (max(n + 1, len(tail)) - len(tail)) + tail
