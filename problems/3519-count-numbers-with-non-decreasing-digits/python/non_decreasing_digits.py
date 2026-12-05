class Solution:
    def countNumbers(self, l: str, r: str, b: int) -> int:
        mod = 10**9 + 7

        def to_base(s: str) -> List[int]:
            x, d = int(s), []
            while x:
                x, rem = divmod(x, b)
                d.append(rem)
            return d[::-1] or [0]

        def count(x: List[int]) -> int:
            """Numbers from 0 to x (in base b) whose digits never go down; leading zeros are fine."""
            free = [0] * b  # already below x: ways ending with each last digit
            last, on_x = 0, True  # the last digit while still equal to x
            for d in x:
                nxt = list(accumulate(free))  # any earlier last digit <= e
                if on_x:
                    for e in range(last, d):
                        nxt[e] += 1  # leave x here with a smaller digit
                    if d >= last:
                        last = d
                    else:
                        on_x = False  # x itself goes down here
                free = [v % mod for v in nxt]
            return (sum(free) + on_x) % mod

        lb = to_base(l)
        ok_l = all(a <= c for a, c in zip(lb, lb[1:]))
        return (count(to_base(r)) - count(lb) + ok_l) % mod
