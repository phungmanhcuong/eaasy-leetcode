class Solution:
    def carFleet(self, target: int, position: List[int], speed: List[int]) -> int:
        fleets = 0
        slowest = 0.0  # arrival time of the fleet directly ahead
        for pos, spd in sorted(zip(position, speed), reverse=True):  # nearest to the target first
            time = (target - pos) / spd  # if nothing were in the way
            if time > slowest:
                fleets += 1  # it cannot catch the fleet ahead: it leads a new fleet
                slowest = time
            # otherwise it catches up and travels at the fleet's pace
        return fleets
