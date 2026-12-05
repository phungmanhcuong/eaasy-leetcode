class MyQueue:
    def __init__(self):
        self.inbox = []  # receives pushes; newest on top
        self.outbox = []  # serves pops; oldest on top

    def push(self, x: int) -> None:
        self.inbox.append(x)

    def pop(self) -> int:
        self._refill()
        return self.outbox.pop()

    def peek(self) -> int:
        self._refill()
        return self.outbox[-1]

    def empty(self) -> bool:
        return not self.inbox and not self.outbox

    def _refill(self) -> None:
        """Moves everything across only when the out-stack has run dry; the move reverses the order."""
        if not self.outbox:
            while self.inbox:
                self.outbox.append(self.inbox.pop())
