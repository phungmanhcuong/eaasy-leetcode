class MyStack:
    def __init__(self):
        self.main = deque()  # elements in arrival order: the newest is at the back
        self.spare = deque()

    def push(self, x: int) -> None:
        self.main.append(x)

    def pop(self) -> int:
        while len(self.main) > 1:
            self.spare.append(self.main.popleft())  # park everything except the newest element
        newest = self.main.popleft()
        self.main, self.spare = self.spare, self.main  # the spare queue now holds the stack
        return newest

    def top(self) -> int:
        newest = self.pop()
        self.main.append(newest)  # put it back; it is again the newest
        return newest

    def empty(self) -> bool:
        return not self.main
