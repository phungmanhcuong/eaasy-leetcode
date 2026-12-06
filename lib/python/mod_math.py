MOD = 10**9 + 7


class Binomials:
    """n choose k modulo a prime, O(1) per query after O(n) setup."""

    def __init__(self, n: int, mod: int = MOD):
        self.mod = mod
        self.fact = [1] * (n + 1)
        for i in range(1, n + 1):
            self.fact[i] = self.fact[i - 1] * i % mod
        self.inv = [1] * (n + 1)
        self.inv[n] = pow(self.fact[n], mod - 2, mod)  # Fermat: a^(p-2) is the inverse of a
        for i in range(n, 0, -1):
            self.inv[i - 1] = self.inv[i] * i % mod

    def choose(self, n: int, k: int) -> int:
        if k < 0 or k > n:
            return 0
        return self.fact[n] * self.inv[k] % self.mod * self.inv[n - k] % self.mod


def primes_up_to(n: int) -> list:
    """Sieve of Eratosthenes."""
    if n < 2:
        return []
    is_prime = bytearray([1]) * (n + 1)
    is_prime[0] = is_prime[1] = 0
    for p in range(2, int(n**0.5) + 1):
        if is_prime[p]:
            is_prime[p * p::p] = bytearray(len(range(p * p, n + 1, p)))  # cross out multiples from p^2
    return [i for i in range(n + 1) if is_prime[i]]
