class Solution:
    def canVisitAllRooms(self, rooms: List[List[int]]) -> bool:
        seen = {0}
        stack = [0]
        while stack:
            room = stack.pop()
            for key in rooms[room]:
                if key not in seen:
                    seen.add(key)  # mark when the key is picked up: each room enters the stack once
                    stack.append(key)
        return len(seen) == len(rooms)
