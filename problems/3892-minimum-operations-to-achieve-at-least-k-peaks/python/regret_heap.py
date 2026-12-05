class Solution:
    def minOperations(self, nums: List[int], k: int) -> int:
        n = len(nums)
        if k == 0:
            return 0
        if k > n // 2:
            return -1  # peaks cannot be neighbours
        val = [max(0, max(nums[i - 1], nums[(i + 1) % n]) + 1 - nums[i]) for i in range(n)]  # cost to make i a peak
        left = [(i - 1) % n for i in range(n)]
        right = [(i + 1) % n for i in range(n)]
        gone = [False] * n
        heap = [(v, i) for i, v in enumerate(val)]
        heapq.heapify(heap)
        total = picked = 0
        while picked < k:
            v, x = heapq.heappop(heap)
            if gone[x] or v != val[x]:
                continue  # stale entry
            total += v
            picked += 1
            l, r = left[x], right[x]
            val[x] = val[l] + val[r] - val[x]  # taking this later = swap x for both neighbours
            gone[l] = gone[r] = True
            left[x], right[x] = left[l], right[r]
            right[left[x]] = x
            left[right[x]] = x
            heapq.heappush(heap, (val[x], x))
        return total
