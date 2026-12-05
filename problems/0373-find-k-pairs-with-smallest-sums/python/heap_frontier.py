class Solution:
    def kSmallestPairs(self, nums1: List[int], nums2: List[int], k: int) -> List[List[int]]:
        m, n = len(nums1), len(nums2)
        heap = [(nums1[0] + nums2[0], 0, 0)]
        seen = {(0, 0)}
        res = []
        while heap and len(res) < k:
            _, i, j = heappop(heap)
            res.append([nums1[i], nums2[j]])
            # the two cells that can follow (i, j) in sorted order; each cell is pushed only once
            for ni, nj in ((i + 1, j), (i, j + 1)):
                if ni < m and nj < n and (ni, nj) not in seen:
                    seen.add((ni, nj))
                    heappush(heap, (nums1[ni] + nums2[nj], ni, nj))
        return res
