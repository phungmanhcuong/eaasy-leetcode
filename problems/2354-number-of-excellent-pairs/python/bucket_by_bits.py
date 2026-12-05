class Solution:
    def countExcellentPairs(self, nums: List[int], k: int) -> int:
        bucket = Counter(bin(x).count("1") for x in set(nums))  # duplicates do not create new pairs
        return sum(ca * cb for a, ca in bucket.items() for b, cb in bucket.items() if a + b >= k)  # ordered pairs
