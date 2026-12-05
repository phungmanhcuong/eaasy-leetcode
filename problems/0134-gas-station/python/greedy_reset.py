class Solution:
    def canCompleteCircuit(self, gas: List[int], cost: List[int]) -> int:
        total = 0  # balance over the whole circle
        tank = 0  # balance since the current candidate start
        start = 0
        for i in range(len(gas)):
            gain = gas[i] - cost[i]
            total += gain
            tank += gain
            if tank < 0:
                # no station from `start` to i can be the answer: begin again after i
                start = i + 1
                tank = 0
        return start if total >= 0 else -1
