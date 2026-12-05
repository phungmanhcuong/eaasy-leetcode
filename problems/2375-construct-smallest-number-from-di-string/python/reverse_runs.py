class Solution:
    def smallestNumber(self, pattern: str) -> str:
        res, stack = [], []
        for i in range(len(pattern) + 1):
            stack.append(str(i + 1))  # the next smallest number
            if i == len(pattern) or pattern[i] == "I":
                while stack:
                    res.append(stack.pop())  # a run of D's comes out reversed
        return "".join(res)
