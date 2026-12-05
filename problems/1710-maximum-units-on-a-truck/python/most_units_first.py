class Solution:
    def maximumUnits(self, boxTypes: List[List[int]], truckSize: int) -> int:
        units = 0
        for count, per_box in sorted(boxTypes, key=lambda t: -t[1]):  # most units per box first
            take = min(truckSize, count)
            units += take * per_box
            truckSize -= take
            if truckSize == 0:
                break
        return units
