class Solution:
    def goodDaysToRobBank(self, security: List[int], time: int) -> List[int]:
        n = len(security)
        down, up = [0] * n, [0] * n  # days in a row before i not going up / after i not going down
        for i in range(1, n):
            if security[i] <= security[i - 1]:
                down[i] = down[i - 1] + 1
        for i in range(n - 2, -1, -1):
            if security[i] <= security[i + 1]:
                up[i] = up[i + 1] + 1
        return [i for i in range(n) if down[i] >= time and up[i] >= time]
