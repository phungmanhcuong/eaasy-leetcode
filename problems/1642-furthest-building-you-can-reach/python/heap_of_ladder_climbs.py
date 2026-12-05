class Solution:
    def furthestBuilding(self, heights: List[int], bricks: int, ladders: int) -> int:
        ladder_climbs = []  # climbs covered by ladders, smallest on top
        for i in range(len(heights) - 1):
            climb = heights[i + 1] - heights[i]
            if climb <= 0:
                continue  # going down is free
            heapq.heappush(ladder_climbs, climb)
            if len(ladder_climbs) > ladders:
                bricks -= heapq.heappop(ladder_climbs)  # the smallest climb uses bricks instead
                if bricks < 0:
                    return i  # cannot reach building i + 1
        return len(heights) - 1
