class MyStack:
    def __init__(self):
        self.queue = deque()  # used as a queue only: append on the right, popleft on the left

    def push(self, x: int) -> None:
        self.queue.append(x)
        for _ in range(len(self.queue) - 1):
            self.queue.append(self.queue.popleft())  # move everything that was there before behind x

    def pop(self) -> int:
        return self.queue.popleft()

    def top(self) -> int:
        return self.queue[0]

    def empty(self) -> bool:
        return not self.queue
