class Solution:
    def differenceOfSums(self, n: int, m: int) -> int:
        total = n * (n + 1) // 2
        k = n // m  # how many multiples of m are in 1..n
        divisible = m * k * (k + 1) // 2
        return total - 2 * divisible  # (total - divisible) - divisible
