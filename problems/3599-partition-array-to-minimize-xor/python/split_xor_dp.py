class Solution:
    def minXor(self, nums: List[int], k: int) -> int:
        n = len(nums)
        px = [0]  # prefix XORs
        for x in nums:
            px.append(px[-1] ^ x)
        prev = [inf] + px[1:]  # one piece: the whole prefix
        for j in range(2, k + 1):
            cur = [inf] * (n + 1)
            for i in range(j, n + 1):
                cur[i] = min(max(prev[t], px[i] ^ px[t]) for t in range(j - 1, i))  # last piece nums[t .. i-1]
            prev = cur
        return prev[n]
