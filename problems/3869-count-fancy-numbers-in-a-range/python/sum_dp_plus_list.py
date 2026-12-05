class Solution:
    def countFancy(self, l: int, r: int) -> int:
        def good(v: int) -> bool:
            s = str(v)
            return all(a < b for a, b in zip(s, s[1:])) or all(a > b for a, b in zip(s, s[1:]))

        goods = set()  # every good number: a set of digits in increasing or decreasing order
        for mask in range(1, 1 << 10):
            digits = [x for x in range(10) if mask >> x & 1]
            if digits[0] != 0:
                goods.add(int("".join(map(str, digits))))  # increasing, no leading zero
            goods.add(int("".join(map(str, reversed(digits)))))  # decreasing
        goods.discard(0)

        def sum_counts(n: int) -> List[int]:
            """bySum[s] = numbers in [0, n] with digit sum s."""
            d = list(map(int, str(n)))
            ways = [0] * (9 * len(d) + 1)  # prefixes already below n's prefix, by digit sum
            tight = 0
            for c in d:
                nxt = [0] * len(ways)
                for s, w in enumerate(ways):
                    if w:
                        for x in range(10):
                            if s + x < len(nxt):
                                nxt[s + x] += w
                for x in range(c):
                    nxt[tight + x] += 1  # leave n's prefix here with a smaller digit
                tight += c
                ways = nxt
            ways[tight] += 1  # n itself
            return ways

        def up_to(n: int) -> int:
            if n <= 0:
                return 0
            by_sum = sum_counts(n)
            total = sum(c for s, c in enumerate(by_sum) if s >= 1 and good(s))  # the digit sum is good
            total += sum(1 for g in goods if g <= n and not good(sum(map(int, str(g)))))  # good itself, not yet counted
            return total

        return up_to(r) - up_to(l - 1)
