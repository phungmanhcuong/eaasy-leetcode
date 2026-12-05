class Solution:
    def simplifiedFractions(self, n: int) -> List[str]:
        return [f"{num}/{den}" for den in range(2, n + 1) for num in range(1, den)
                if gcd(num, den) == 1]  # no common factor: already in lowest terms
