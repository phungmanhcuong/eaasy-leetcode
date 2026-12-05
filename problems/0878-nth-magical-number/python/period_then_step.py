class Solution:
    def nthMagicalNumber(self, n: int, a: int, b: int) -> int:
        lcm = a * b // gcd(a, b)
        per_period = lcm // a + lcm // b - 1  # magical numbers in each block of length lcm
        periods, rest = divmod(n, per_period)
        value = 0  # the rest-th magical number counted from the start of a block
        next_a, next_b = a, b
        for _ in range(rest):  # merge the two progressions
            value = min(next_a, next_b)
            if next_a == value:
                next_a += a
            if next_b == value:
                next_b += b
        return (periods * lcm + value) % 1_000_000_007
