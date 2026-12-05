class Solution:
    def alternatingXOR(self, nums: List[int], target1: int, target2: int) -> int:
        mod = 10**9 + 7
        even_end = Counter({0: 1})  # prefix XOR -> ways with an even number of blocks so far (the empty start)
        odd_end = Counter()  # ... with an odd number of blocks
        p = odd = even = 0
        for x in nums:
            p ^= x
            odd = even_end[p ^ target1] % mod  # next block should be target1
            even = odd_end[p ^ target2] % mod  # next block should be target2
            odd_end[p] += odd
            even_end[p] += even
        return (odd + even) % mod  # partitions that end exactly at the last number
