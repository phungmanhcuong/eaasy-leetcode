class Solution:
    def countTriplets(self, nums: List[int]) -> int:
        pairs = [0] * (1 << 16)  # pairs[v]: ordered pairs with nums[i] & nums[j] == v
        for a in nums:
            for b in nums:
                pairs[a & b] += 1
        total = 0
        for c in nums:
            free = ~c & 0xFFFF  # a pair value works iff all its bits lie where c has zeros
            sub = free
            while True:  # every submask of `free`, down to 0
                total += pairs[sub]
                if sub == 0:
                    break
                sub = (sub - 1) & free
        return total
