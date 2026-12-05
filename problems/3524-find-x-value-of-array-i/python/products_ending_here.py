class Solution:
    def resultArray(self, nums: List[int], k: int) -> List[int]:
        total = [0] * k
        ending = [0] * k  # subarrays ending here, by product mod k
        for x in nums:
            r = x % k
            nxt = [0] * k
            for p, c in enumerate(ending):
                nxt[p * r % k] += c  # extend each one by x
            nxt[r] += 1  # x alone
            ending = nxt
            total = [a + b for a, b in zip(total, ending)]
        return total
