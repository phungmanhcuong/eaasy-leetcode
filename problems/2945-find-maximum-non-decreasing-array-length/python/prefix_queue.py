class Solution:
    def findMaximumLength(self, nums: List[int]) -> int:
        n = len(nums)
        pre = [0] * (n + 1)
        for i, x in enumerate(nums):
            pre[i + 1] = pre[i] + x
        pieces = [0] * (n + 1)  # most pieces for the first i numbers
        last = [0] * (n + 1)  # the smallest possible last piece for that
        queue = deque([0])  # candidate split points j, with pre[j] + last[j] rising
        for i in range(1, n + 1):
            # move to the largest j whose next piece (pre[i] - pre[j]) is big enough
            while len(queue) > 1 and pre[queue[1]] + last[queue[1]] <= pre[i]:
                queue.popleft()
            j = queue[0]
            pieces[i] = pieces[j] + 1
            last[i] = pre[i] - pre[j]
            while queue and pre[queue[-1]] + last[queue[-1]] >= pre[i] + last[i]:
                queue.pop()  # a later split point that is at least as easy to use replaces it
            queue.append(i)
        return pieces[n]
