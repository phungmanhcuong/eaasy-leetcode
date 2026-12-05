class Solution:
    def dailyTemperatures(self, temperatures: List[int]) -> List[int]:
        res = [0] * len(temperatures)
        waiting = []  # indices of days without a warmer day yet; their temperatures decrease
        for i, t in enumerate(temperatures):
            while waiting and temperatures[waiting[-1]] < t:
                day = waiting.pop()
                res[day] = i - day  # today is the first warmer day for it
            waiting.append(i)
        return res  # days still on the stack keep 0
