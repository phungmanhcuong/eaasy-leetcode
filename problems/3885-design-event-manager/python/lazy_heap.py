class EventManager:
    def __init__(self, events: List[List[int]]):
        self.priority = {eid: p for eid, p in events}  # active events only
        self.heap = [(-p, eid) for eid, p in events]  # highest priority, then smallest id
        heapq.heapify(self.heap)

    def updatePriority(self, eventId: int, newPriority: int) -> None:
        self.priority[eventId] = newPriority
        heapq.heappush(self.heap, (-newPriority, eventId))  # the old entry becomes stale

    def pollHighest(self) -> int:
        while self.heap:
            p, eid = heapq.heappop(self.heap)
            if self.priority.get(eid) == -p:
                del self.priority[eid]  # no longer active
                return eid
        return -1
