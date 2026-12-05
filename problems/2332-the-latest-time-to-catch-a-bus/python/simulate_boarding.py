class Solution:
    def latestTimeCatchTheBus(self, buses: List[int], passengers: List[int], capacity: int) -> int:
        buses, passengers = sorted(buses), sorted(passengers)
        taken = set(passengers)
        j = seats = 0  # j: the next passenger to board
        for bus in buses:
            seats = 0
            while seats < capacity and j < len(passengers) and passengers[j] <= bus:
                j += 1
                seats += 1
        # on the last bus: if there was room, arrive when it leaves; if full, beat its last passenger
        t = buses[-1] if seats < capacity else passengers[j - 1]
        while t in taken:
            t -= 1  # nobody may arrive at the same time as another passenger
        return t
