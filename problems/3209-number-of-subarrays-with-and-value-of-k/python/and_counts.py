class Solution:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        ending = Counter()  # AND value -> how many subarrays ending here have it
        total = 0
        for x in nums:
            nxt = Counter({x: 1})  # the subarray with just x
            for v, c in ending.items():
                nxt[v & x] += c  # extend by x
            total += nxt[k]
            ending = nxt
        return total
