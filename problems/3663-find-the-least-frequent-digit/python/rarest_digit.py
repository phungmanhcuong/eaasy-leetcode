class Solution:
    def getLeastFrequentDigit(self, n: int) -> int:
        count = Counter(str(n))
        return int(min(count, key=lambda d: (count[d], d)))  # fewest copies, then the smaller digit
