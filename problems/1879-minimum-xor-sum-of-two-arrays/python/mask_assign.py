class Solution:
    def minimumXORSum(self, nums1: List[int], nums2: List[int]) -> int:
        n = len(nums1)
        best = [inf] * (1 << n)  # best[used]: smallest sum, the first popcount(used) of nums1 matched
        best[0] = 0
        for used in range(1 << n):
            if best[used] == inf:
                continue
            i = used.bit_count()  # the next element of nums1 to match
            if i == n:
                continue
            for j in range(n):
                if not used >> j & 1:
                    nxt = used | 1 << j
                    best[nxt] = min(best[nxt], best[used] + (nums1[i] ^ nums2[j]))
        return best[-1]
