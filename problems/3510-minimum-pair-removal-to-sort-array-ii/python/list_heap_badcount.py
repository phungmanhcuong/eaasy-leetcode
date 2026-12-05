class Solution:
    def minimumPairRemoval(self, nums: List[int]) -> int:
        n = len(nums)
        val = list(nums)
        nxt = [i + 1 if i + 1 < n else -1 for i in range(n)]
        prv = [i - 1 for i in range(n)]
        alive = [True] * n
        bad = sum(1 for i in range(n - 1) if val[i] > val[i + 1])  # neighbour pairs out of order

        def out_of_order(i: int) -> int:
            return 1 if nxt[i] != -1 and val[i] > val[nxt[i]] else 0

        heap = [(val[i] + val[i + 1], i, i + 1) for i in range(n - 1)]  # ties: the leftmost first
        heapq.heapify(heap)
        ops = 0
        while bad:
            s, i, j = heapq.heappop(heap)
            if not alive[i] or not alive[j] or nxt[i] != j or val[i] + val[j] != s:
                continue  # an old entry
            p, q = prv[i], nxt[j]
            bad -= (out_of_order(p) if p != -1 else 0) + out_of_order(i) + out_of_order(j)  # these pairs change
            val[i] += val[j]  # j merges into i
            alive[j] = False
            nxt[i] = q
            if q != -1:
                prv[q] = i
                heapq.heappush(heap, (val[i] + val[q], i, q))
            if p != -1:
                heapq.heappush(heap, (val[p] + val[i], p, i))
            bad += (out_of_order(p) if p != -1 else 0) + out_of_order(i)
            ops += 1
        return ops
