class Solution:
    def totalSteps(self, nums: List[int]) -> int:
        stack = []  # (value, step at which it is removed; 0 = never)
        answer = 0
        for x in nums:
            steps = 0
            while stack and stack[-1][0] <= x:
                steps = max(steps, stack.pop()[1])  # x can only go after these are gone
            steps = steps + 1 if stack else 0  # nothing bigger on the left: x stays forever
            answer = max(answer, steps)
            stack.append((x, steps))
        return answer
