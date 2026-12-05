class Solution:
    def minOperations(self, nums: List[int]) -> int:
        n = len(nums)
        pos0 = nums.index(0)
        fwd_ok = all(nums[(pos0 + i) % n] == i for i in range(n))  # reading forward from 0 gives 0, 1, 2, ...
        back_ok = all(nums[(pos0 - i) % n] == i for i in range(n))  # reading backward from 0 gives 0, 1, 2, ...
        # state: current array[i] = nums[(dir * i + off) % n]
        start = (1, 0)
        dist = {start: 0}
        queue = deque([start])
        while queue:
            d, off = queue.popleft()
            if off == pos0 and (fwd_ok if d == 1 else back_ok):
                return dist[(d, off)]  # the array now reads 0, 1, ..., n - 1
            for nxt in ((d, (off + d) % n), (-d, (off + d * (n - 1)) % n)):  # rotate left by one, reverse
                if nxt not in dist:
                    dist[nxt] = dist[(d, off)] + 1
                    queue.append(nxt)
        return -1
