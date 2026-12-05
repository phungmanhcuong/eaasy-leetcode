class TaskManager:
    def __init__(self, tasks: List[List[int]]):
        self.priority = {}  # taskId -> current priority
        self.owner = {}  # taskId -> userId
        self.heap = []  # (-priority, -taskId): highest priority, then highest taskId
        for user, task, prio in tasks:
            self.add(user, task, prio)

    def add(self, userId: int, taskId: int, priority: int) -> None:
        self.owner[taskId] = userId
        self.priority[taskId] = priority
        heapq.heappush(self.heap, (-priority, -taskId))

    def edit(self, taskId: int, newPriority: int) -> None:
        self.priority[taskId] = newPriority
        heapq.heappush(self.heap, (-newPriority, -taskId))  # the old entry becomes stale

    def rmv(self, taskId: int) -> None:
        del self.priority[taskId]  # its heap entries become stale
        del self.owner[taskId]

    def execTop(self) -> int:
        while self.heap:
            prio, task = heapq.heappop(self.heap)
            if self.priority.get(-task) == -prio:  # still up to date
                user = self.owner[-task]
                self.rmv(-task)
                return user
        return -1
