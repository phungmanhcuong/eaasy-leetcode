class Solution:
    def countSubarrays(self, nums: List[int], k: int, m: int) -> int:
        cnt_a, cnt_b = Counter(), Counter()  # windows [a, r] (at most k distinct) and [b, r] (at most k - 1)
        a = b = 0
        occ = defaultdict(list)  # positions of each value so far
        last = {}
        heap = []  # (q, time, value)
        total = 0
        for r, v in enumerate(nums):
            cnt_a[v] += 1
            cnt_b[v] += 1
            while len(cnt_a) > k:
                cnt_a[nums[a]] -= 1
                if cnt_a[nums[a]] == 0:
                    del cnt_a[nums[a]]
                a += 1
            while len(cnt_b) > k - 1:
                cnt_b[nums[b]] -= 1
                if cnt_b[nums[b]] == 0:
                    del cnt_b[nums[b]]
                b += 1
            occ[v].append(r)
            last[v] = r
            q = occ[v][-m] if len(occ[v]) >= m else -1  # left end must be at or before this
            heapq.heappush(heap, (q, r, v))
            hi = b - 1  # left ends a .. b - 1 have exactly k distinct values
            if a > hi:
                continue
            while heap[0][1] != last[heap[0][2]] or last[heap[0][2]] < hi:
                heapq.heappop(heap)  # out of date, or the value is no longer in [hi, r]
            bound = min(hi, heap[0][0])
            if bound >= a:
                total += bound - a + 1
        return total
