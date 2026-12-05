class Solution:
    def minPenalty(self, period: int, lights: List[int], arrivalTime: List[int]) -> int:
        green = max(lights)  # the longest green phase is best for every car
        return max((period - t % period for t in arrivalTime if t % period >= green), default=0)  # wait for the next green
