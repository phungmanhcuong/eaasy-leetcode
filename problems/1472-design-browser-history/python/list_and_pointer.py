class BrowserHistory:
    def __init__(self, homepage: str):
        self.pages = [homepage]
        self.current = 0  # index of the page shown now
        self.last = 0  # index of the last page you can go forward to

    def visit(self, url: str) -> None:
        self.current += 1
        if self.current < len(self.pages):
            self.pages[self.current] = url  # overwrite: the old forward pages are gone
        else:
            self.pages.append(url)
        self.last = self.current

    def back(self, steps: int) -> str:
        self.current = max(0, self.current - steps)
        return self.pages[self.current]

    def forward(self, steps: int) -> str:
        self.current = min(self.last, self.current + steps)
        return self.pages[self.current]
