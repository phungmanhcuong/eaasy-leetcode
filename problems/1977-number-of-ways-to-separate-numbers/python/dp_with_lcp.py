class Solution:
    def numberOfCombinations(self, num: str) -> int:
        mod = 1_000_000_007
        n = len(num)
        lcp = [[0] * (n + 1) for _ in range(n + 1)]  # common prefix length of num[a:] and num[b:]
        for a in range(n - 1, -1, -1):
            for b in range(n - 1, -1, -1):
                if num[a] == num[b]:
                    lcp[a][b] = lcp[a + 1][b + 1] + 1

        def not_bigger(a: int, b: int, length: int) -> bool:  # num[a:a+length] <= num[b:b+length]?
            common = lcp[a][b]
            return common >= length or num[a + common] < num[b + common]

        total = [[0] * (n + 1) for _ in range(n + 1)]  # total[i][l]: splits of num[:i], last number length 1..l
        for i in range(1, n + 1):
            for l in range(1, i + 1):
                j = i - l  # the last number is num[j:i]
                ways = 0
                if num[j] != "0":
                    if j == 0:
                        ways = 1  # the only number
                    else:
                        ways = total[j][min(l - 1, j)]  # a shorter previous number is always smaller
                        if j - l >= 0 and not_bigger(j - l, j, l):
                            ways += total[j][l] - total[j][l - 1]  # equal length, not bigger
                total[i][l] = (total[i][l - 1] + ways) % mod
        return total[n][n]
