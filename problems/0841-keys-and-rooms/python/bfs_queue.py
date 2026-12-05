class Solution:
    def canVisitAllRooms(self, rooms: List[List[int]]) -> bool:
        seen = {0}
        queue = deque([0])
        while queue:
            room = queue.popleft()
            for key in rooms[room]:
                if key not in seen:
                    seen.add(key)
                    queue.append(key)
        return len(seen) == len(rooms)
