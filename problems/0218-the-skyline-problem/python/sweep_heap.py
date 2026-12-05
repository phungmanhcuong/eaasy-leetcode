class Solution:
    def getSkyline(self, buildings: List[List[int]]) -> List[List[int]]:
        # the x positions where the outline can change: every left and right edge
        xs = sorted({x for left, right, _ in buildings for x in (left, right)})
        live = []  # live buildings as (-height, right edge): tallest on top; ended ones are removed lazily
        res = []
        nxt = 0  # next building to add (the input is sorted by left edge)
        prev_height = 0
        for x in xs:
            while nxt < len(buildings) and buildings[nxt][0] <= x:
                heappush(live, (-buildings[nxt][2], buildings[nxt][1]))
                nxt += 1
            while live and live[0][1] <= x:
                heappop(live)  # the tallest one has ended at or before x: it does not count any more
            height = -live[0][0] if live else 0
            if height != prev_height:
                res.append([x, height])
                prev_height = height
        return res
