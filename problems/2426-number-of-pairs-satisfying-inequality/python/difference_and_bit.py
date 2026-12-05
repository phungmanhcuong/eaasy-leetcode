class Solution:
    def numberOfPairs(self, nums1: List[int], nums2: List[int], diff: int) -> int:
        d = [a - b for a, b in zip(nums1, nums2)]  # the condition becomes d[i] <= d[j] + diff
        sorted_d = sorted(d)
        n = len(d)
        tree = [0] * (n + 1)  # Fenwick tree over positions in sorted_d
        pairs = 0
        for x in d:
            k = bisect_right(sorted_d, x + diff)  # how many values are <= x + diff
            while k > 0:
                pairs += tree[k]  # earlier d[i] that are small enough
                k -= k & -k
            k = bisect_right(sorted_d, x)  # x's place (1-based, last copy)
            while k <= n:
                tree[k] += 1
                k += k & -k
        return pairs
