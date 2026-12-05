class Solution:
    def minSplitMerge(self, nums1: List[int], nums2: List[int]) -> int:
        start, goal = tuple(nums1), tuple(nums2)
        n = len(start)
        dist = {start: 0}
        queue = deque([start])
        while queue:
            a = queue.popleft()
            if a == goal:
                return dist[a]
            for l in range(n):
                for r in range(l, n):  # cut out a[l .. r]
                    piece, rest = a[l:r + 1], a[:l] + a[r + 1:]
                    for pos in range(len(rest) + 1):  # paste it back at pos
                        b = rest[:pos] + piece + rest[pos:]
                        if b not in dist:
                            dist[b] = dist[a] + 1
                            queue.append(b)
        return -1
