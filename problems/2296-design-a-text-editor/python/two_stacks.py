class TextEditor:
    def __init__(self):
        self.left = []  # text before the cursor
        self.right = []  # text after the cursor, stored backwards

    def addText(self, text: str) -> None:
        self.left.extend(text)

    def deleteText(self, k: int) -> int:
        d = min(k, len(self.left))
        del self.left[len(self.left) - d :]
        return d

    def cursorLeft(self, k: int) -> str:
        for _ in range(min(k, len(self.left))):
            self.right.append(self.left.pop())  # move one letter across the cursor
        return "".join(self.left[-10:])  # up to 10 letters left of the cursor

    def cursorRight(self, k: int) -> str:
        for _ in range(min(k, len(self.right))):
            self.left.append(self.right.pop())
        return "".join(self.left[-10:])
