class MyQueue:
    def __init__(self):
        self.stack = []  # always in queue order: oldest on top
        self.helper = []

    def push(self, x: int) -> None:
        while self.stack:
            self.helper.append(self.stack.pop())  # lift everything off
        self.stack.append(x)  # the new element goes to the bottom
        while self.helper:
            self.stack.append(self.helper.pop())  # and everything back on top of it

    def pop(self) -> int:
        return self.stack.pop()

    def peek(self) -> int:
        return self.stack[-1]

    def empty(self) -> bool:
        return not self.stack
