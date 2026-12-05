class Solution:
    def countPartitions(self, nums: List[int], k: int) -> int:
        mod = 10**9 + 7
        n = len(nums)
        ways = [1] + [0] * n  # ways[i]: ways to split the first i numbers
        pre = [0, 1]  # pre[i]: ways[0] + ... + ways[i-1]
        max_q, min_q = deque(), deque()  # indexes with values going down / going up
        left = 0  # leftmost start of the last piece
        for i, x in enumerate(nums):
            while max_q and nums[max_q[-1]] <= x:
                max_q.pop()
            max_q.append(i)
            while min_q and nums[min_q[-1]] >= x:
                min_q.pop()
            min_q.append(i)
            while nums[max_q[0]] - nums[min_q[0]] > k:  # the piece is too spread out
                left += 1
                if max_q[0] < left:
                    max_q.popleft()
                if min_q[0] < left:
                    min_q.popleft()
            ways[i + 1] = (pre[i + 1] - pre[left]) % mod  # last piece starts at left .. i
            pre.append((pre[-1] + ways[i + 1]) % mod)
        return ways[n]
