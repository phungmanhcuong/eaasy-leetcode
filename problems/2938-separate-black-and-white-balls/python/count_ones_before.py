class Solution:
    def minimumSteps(self, s: str) -> int:
        steps = ones = 0  # ones: 1s seen so far
        for c in s:
            if c == "1":
                ones += 1
            else:
                steps += ones  # this 0 must pass every 1 on its left
        return steps
