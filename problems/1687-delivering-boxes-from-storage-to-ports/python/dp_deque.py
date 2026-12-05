class Solution:
    def boxDelivering(self, boxes: List[List[int]], portsCount: int, maxBoxes: int, maxWeight: int) -> int:
        n = len(boxes)
        changes = [0] * (n + 1)  # changes[i]: port changes between boxes 1..i (1-based)
        weight = [0] * (n + 1)  # total weight of boxes 1..i
        for i in range(1, n + 1):
            weight[i] = weight[i - 1] + boxes[i - 1][1]
            changes[i] = changes[i - 1] + (1 if i > 1 and boxes[i - 1][0] != boxes[i - 2][0] else 0)
        dp = [0] * (n + 1)  # dp[i]: fewest trips to deliver boxes 1..i
        window = deque([0])  # candidate j, with dp[j] - changes[j + 1] increasing
        for i in range(1, n + 1):
            # drop starts that break the box or weight limit for a load of boxes j+1..i
            while i - window[0] > maxBoxes or weight[i] - weight[window[0]] > maxWeight:
                window.popleft()
            j = window[0]
            dp[i] = dp[j] - changes[j + 1] + changes[i] + 2  # go out, visit each port change, come back
            if i < n:
                key = dp[i] - changes[i + 1]
                while window and dp[window[-1]] - changes[window[-1] + 1] >= key:
                    window.pop()  # never better than i from now on
                window.append(i)
        return dp[n]
