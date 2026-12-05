class Solution:
    def handleQuery(self, nums1: List[int], nums2: List[int], queries: List[List[int]]) -> List[int]:
        n = len(nums1)
        ones = [0] * (4 * n)  # 1s in each segment
        flip = [False] * (4 * n)  # a flip waiting to be pushed to the children

        def build(node, lo, hi):
            if lo == hi:
                ones[node] = nums1[lo]
                return
            mid = (lo + hi) // 2
            build(2 * node, lo, mid)
            build(2 * node + 1, mid + 1, hi)
            ones[node] = ones[2 * node] + ones[2 * node + 1]

        def apply(node, lo, hi):
            ones[node] = (hi - lo + 1) - ones[node]  # flipping turns 1s into 0s and back
            flip[node] = not flip[node]

        def update(node, lo, hi, l, r):
            if r < lo or hi < l:
                return
            if l <= lo and hi <= r:
                apply(node, lo, hi)
                return
            mid = (lo + hi) // 2
            if flip[node]:  # pass the waiting flip down first
                apply(2 * node, lo, mid)
                apply(2 * node + 1, mid + 1, hi)
                flip[node] = False
            update(2 * node, lo, mid, l, r)
            update(2 * node + 1, mid + 1, hi, l, r)
            ones[node] = ones[2 * node] + ones[2 * node + 1]

        build(1, 0, n - 1)
        total = sum(nums2)
        out = []
        for kind, a, b in queries:
            if kind == 1:
                update(1, 0, n - 1, a, b)
            elif kind == 2:
                total += a * ones[1]  # every 1 in nums1 adds p to its nums2 partner
            else:
                out.append(total)
        return out
