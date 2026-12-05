class Solution:
    def countPairs(self, nums: List[int], k: int) -> int:
        groups = Counter(gcd(x, k) for x in nums)  # gcd(x, k) -> how many numbers have it
        pairs = 0
        for a, ca in groups.items():
            for b, cb in groups.items():
                if a * b % k == 0:
                    if a < b:
                        pairs += ca * cb  # two different groups
                    elif a == b:
                        pairs += ca * (ca - 1) // 2  # two numbers from one group
        return pairs
