class RecentCounter:
    def __init__(self):
        self.window = deque()

    def ping(self, t: int) -> int:
        self.window.append(t)
        while self.window[0] < t - 3000:
            self.window.popleft()  # too old now, and for every later call as well
        return len(self.window)
