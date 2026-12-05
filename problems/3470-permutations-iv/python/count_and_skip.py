from math import factorial


class Solution:
    def permute(self, n: int, k: int) -> List[int]:
        def arrangements(o: int, e: int, start_odd: bool) -> int:
            """Alternating orders of o odd and e even numbers that start with the given parity."""
            first, second = (o, e) if start_odd else (e, o)
            if first not in (second, second + 1):
                return 0
            return factorial(o) * factorial(e)

        left = set(range(1, n + 1))
        odd, even = (n + 1) // 2, n // 2
        res, last = [], None  # last: parity of the previous number
        for _ in range(n):
            for x in sorted(left):
                if last is not None and x % 2 == last:
                    continue  # neighbours must have different parity
                o, e = odd - x % 2, even - (1 - x % 2)
                ways = arrangements(o, e, x % 2 == 0)  # the rest must start with the other parity
                if k > ways:
                    k -= ways  # skip every arrangement starting this way
                else:
                    res.append(x)
                    left.remove(x)
                    odd, even, last = o, e, x % 2
                    break
            else:
                return []  # fewer than k arrangements
        return res
