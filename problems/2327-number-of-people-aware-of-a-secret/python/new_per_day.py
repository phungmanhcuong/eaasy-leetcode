class Solution:
    def peopleAwareOfSecret(self, n: int, delay: int, forget: int) -> int:
        mod = 1_000_000_007
        learned = [0] * (n + 1)  # learned[d]: people who learn the secret on day d
        learned[1] = 1
        for d in range(2, n + 1):
            learned[d] = sum(learned[max(1, d - forget + 1) : max(0, d - delay + 1)]) % mod  # sharing today
        return sum(learned[max(1, n - forget + 1) :]) % mod  # they have not forgotten yet
