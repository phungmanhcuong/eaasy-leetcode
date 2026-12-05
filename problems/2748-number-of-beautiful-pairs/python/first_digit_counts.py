class Solution:
    def countBeautifulPairs(self, nums: List[int]) -> int:
        first_count = [0] * 10  # how many earlier numbers start with each digit
        pairs = 0
        for x in nums:
            last = x % 10
            pairs += sum(first_count[d] for d in range(1, 10) if gcd(d, last) == 1)
            first_count[int(str(x)[0])] += 1
        return pairs
