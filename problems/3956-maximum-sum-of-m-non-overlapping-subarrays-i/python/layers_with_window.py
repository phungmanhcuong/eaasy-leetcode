class Solution:
    def maximumSum(self, nums: List[int], m: int, l: int, r: int) -> int:
        n = len(nums)
        pre = [0]
        for x in nums:
            pre.append(pre[-1] + x)
        prev = [0] * (n + 1)  # exactly j - 1 subarrays inside the first i numbers (j - 1 = 0: zero)
        answer = -inf
        for _ in range(m):
            cur = [-inf] * (n + 1)
            window = deque()  # starts t, best prev[t] - pre[t] at the front
            for i in range(1, n + 1):
                t = i - l  # a new start becomes allowed
                if t >= 0 and prev[t] > -inf:
                    key = prev[t] - pre[t]
                    while window and prev[window[-1]] - pre[window[-1]] <= key:
                        window.pop()
                    window.append(t)
                while window and window[0] < i - r:
                    window.popleft()  # too long
                cur[i] = cur[i - 1]  # the i-th number is not in the last subarray
                if window:
                    s = window[0]
                    cur[i] = max(cur[i], prev[s] - pre[s] + pre[i])
            answer = max(answer, cur[n])
            prev = cur
        return answer
