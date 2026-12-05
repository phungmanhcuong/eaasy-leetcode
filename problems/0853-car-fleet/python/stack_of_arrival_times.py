class Solution:
    def carFleet(self, target: int, position: List[int], speed: List[int]) -> int:
        stack = []  # arrival times of the fleets so far; decreasing towards the top
        for pos, spd in sorted(zip(position, speed)):  # farthest from the target first
            time = (target - pos) / spd
            while stack and stack[-1] <= time:
                stack.pop()  # the cars behind would arrive sooner: they are held up by this car
            stack.append(time)
        return len(stack)
