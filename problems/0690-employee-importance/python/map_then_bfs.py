class Solution:
    def getImportance(self, employees: List['Employee'], id: int) -> int:
        by_id = {e.id: e for e in employees}
        total = 0
        queue = deque([id])
        while queue:
            e = by_id[queue.popleft()]
            total += e.importance
            queue.extend(e.subordinates)  # each employee has one manager: nobody is queued twice
        return total
