class Solution:
    def maxXor(self, nums: List[int], k: int) -> int:
        BITS = 15
        child = [[0, 0]]
        cnt = [0]

        def insert(x: int, d: int) -> None:
            node = 0
            for b in range(BITS - 1, -1, -1):
                bit = x >> b & 1
                if not child[node][bit]:
                    child[node][bit] = len(child)
                    child.append([0, 0])
                    cnt.append(0)
                node = child[node][bit]
                cnt[node] += d

        def query(x: int) -> int:  # best x ^ y over the y in the trie
            node = res = 0
            for b in range(BITS - 1, -1, -1):
                want = (x >> b & 1) ^ 1  # the opposite bit gives a 1 here
                c = child[node][want]
                if c and cnt[c] > 0:
                    res |= 1 << b
                    node = c
                else:
                    node = child[node][want ^ 1]
            return res

        pre = [0]
        for x in nums:
            pre.append(pre[-1] ^ x)
        max_q, min_q = deque(), deque()
        left = best = 0
        for r, x in enumerate(nums):
            insert(pre[r], 1)  # r can now be a left end
            while max_q and nums[max_q[-1]] <= x:
                max_q.pop()
            max_q.append(r)
            while min_q and nums[min_q[-1]] >= x:
                min_q.pop()
            min_q.append(r)
            while nums[max_q[0]] - nums[min_q[0]] > k:
                insert(pre[left], -1)  # left is no longer allowed
                left += 1
                if max_q[0] < left:
                    max_q.popleft()
                if min_q[0] < left:
                    min_q.popleft()
            best = max(best, query(pre[r + 1]))
        return best
