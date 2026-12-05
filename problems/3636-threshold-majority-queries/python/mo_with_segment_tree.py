class Solution:
    def subarrayMajority(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        n = len(nums)
        values = sorted(set(nums))
        rank = [bisect_left(values, x) for x in nums]
        size = 1
        while size < len(values):
            size *= 2
        best = [0] * (2 * size)  # largest count in the node's value range
        who = [0] * (2 * size)  # smallest value rank having that count
        for i in range(size):
            who[size + i] = i
        for i in range(size - 1, 0, -1):
            who[i] = who[2 * i]

        def change(r: int, d: int) -> None:
            p = r + size
            best[p] += d
            p //= 2
            while p:
                a, b = 2 * p, 2 * p + 1
                if best[a] >= best[b]:  # ties go to the smaller value
                    best[p], who[p] = best[a], who[a]
                else:
                    best[p], who[p] = best[b], who[b]
                p //= 2

        block = max(1, int(n ** 0.5))
        order = sorted(range(len(queries)), key=lambda i: (queries[i][0] // block, queries[i][1]))  # Mo's order
        res = [0] * len(queries)
        cur_l, cur_r = 0, -1  # the current range is nums[cur_l .. cur_r]
        for qi in order:
            l, r, threshold = queries[qi]
            while cur_r < r:
                cur_r += 1
                change(rank[cur_r], 1)
            while cur_l > l:
                cur_l -= 1
                change(rank[cur_l], 1)
            while cur_r > r:
                change(rank[cur_r], -1)
                cur_r -= 1
            while cur_l < l:
                change(rank[cur_l], -1)
                cur_l += 1
            res[qi] = values[who[1]] if best[1] >= threshold else -1
        return res
