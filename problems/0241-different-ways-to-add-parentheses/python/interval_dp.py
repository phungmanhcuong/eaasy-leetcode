class Solution:
    def diffWaysToCompute(self, expression: str) -> List[int]:
        # tokenise: numbers[i] ops[i] numbers[i+1] ...
        tokens = re.findall(r"\d+|[-+*]", expression)
        numbers = [int(t) for t in tokens[0::2]]
        ops = tokens[1::2]
        n = len(numbers)
        apply = {"+": operator.add, "-": operator.sub, "*": operator.mul}
        # results[i][j]: every value of the sub-expression numbers[i..j]
        results = [[[] for _ in range(n)] for _ in range(n)]
        for i in range(n):
            results[i][i] = [numbers[i]]
        for length in range(2, n + 1):
            for i in range(n - length + 1):
                j = i + length - 1
                for k in range(i, j):  # ops[k] joins numbers[i..k] and numbers[k+1..j]
                    f = apply[ops[k]]
                    results[i][j] += [f(a, b) for a in results[i][k] for b in results[k + 1][j]]
        return results[0][n - 1]
