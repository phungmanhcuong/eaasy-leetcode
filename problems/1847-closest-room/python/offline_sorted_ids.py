class Solution:
    def closestRoom(self, rooms: List[List[int]], queries: List[List[int]]) -> List[int]:
        rooms = sorted(rooms, key=lambda r: -r[1])  # biggest rooms first
        ids = []  # sorted ids of rooms big enough for the current query
        res = [-1] * len(queries)
        nxt = 0
        for qi in sorted(range(len(queries)), key=lambda i: -queries[i][1]):  # biggest minimum size first
            preferred, min_size = queries[qi]
            while nxt < len(rooms) and rooms[nxt][1] >= min_size:
                insort(ids, rooms[nxt][0])
                nxt += 1
            j = bisect_left(ids, preferred)
            options = [ids[k] for k in (j - 1, j) if 0 <= k < len(ids)]
            if options:
                res[qi] = min(options, key=lambda x: (abs(x - preferred), x))  # the smaller id on ties
        return res
