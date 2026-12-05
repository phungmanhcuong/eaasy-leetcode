class Solution:
    def getLengthOfOptimalCompression(self, s: str, k: int) -> int:
        def encoded_length(count: int) -> int:
            """Length of one group: the letter plus its count if the count is above 1."""
            return 1 if count == 1 else 1 + len(str(count))

        n = len(s)
        best = [[0] * (k + 1) for _ in range(n + 1)]  # best[i][left]: shortest encoding of s[i:]
        for i in range(n - 1, -1, -1):
            for left in range(k + 1):
                value = best[i + 1][left - 1] if left else inf  # delete s[i]
                same = deleted = 0  # deleted: other letters removed so the group stays together
                for j in range(i, n):
                    if s[j] == s[i]:
                        same += 1
                    else:
                        deleted += 1
                        if deleted > left:
                            break
                    value = min(value, encoded_length(same) + best[j + 1][left - deleted])
                best[i][left] = value
        return best[0][k]
