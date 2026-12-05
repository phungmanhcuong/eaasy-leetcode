class Solution:
    def minimizeResult(self, expression: str) -> str:
        left, right = expression.split("+")
        best, answer = inf, ""
        for i in range(len(left)):  # '(' before left[i]
            for j in range(1, len(right) + 1):  # ')' after right[j - 1]
                a = int(left[:i]) if i else 1  # nothing in front counts as 1
                d = int(right[j:]) if j < len(right) else 1
                value = a * (int(left[i:]) + int(right[:j])) * d
                if value < best:
                    best, answer = value, f"{left[:i]}({left[i:]}+{right[:j]}){right[j:]}"
        return answer
